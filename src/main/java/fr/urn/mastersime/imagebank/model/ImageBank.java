package fr.urn.mastersime.imagebank.model;

import jakarta.enterprise.context.ApplicationScoped;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

// La banque d'images : une seule instance pour toute l'application
@ApplicationScoped
public class ImageBank {

    private static final List<String> EXTENSIONS = Arrays.asList(".jpg", ".jpeg", ".png", ".gif", ".webp");

    private final List<ImageCategory> categories = new ArrayList<>();

    // Chargement : un sous-dossier = une catégorie, chaque fichier image = une Image
    public void load(String imagesRealPath, String imagesWebPath) {
        categories.clear();
        File root = new File(imagesRealPath);
        File[] folders = root.listFiles(File::isDirectory);
        if (folders == null) {
            return;
        }
        Arrays.sort(folders);
        for (File folder : folders) {
            ImageCategory category = new ImageCategory(folder.getName());
            File[] files = folder.listFiles(this::isImage);
            if (files != null) {
                Arrays.sort(files);
                for (File file : files) {
                    String path = imagesWebPath + "/" + folder.getName() + "/" + file.getName();
                    category.addImage(new Image(file.getName(), path));
                }
            }
            categories.add(category);
        }
    }

    // Filtre sur l'extension du fichier
    private boolean isImage(File file) {
        String name = file.getName().toLowerCase();
        return file.isFile() && EXTENSIONS.stream().anyMatch(name::endsWith);
    }

    // Toutes les catégories
    public List<ImageCategory> getCategories() {
        return categories;
    }

    // Recherche d'une catégorie par son nom (null si absente)
    public ImageCategory getCategory(String name) {
        for (ImageCategory category : categories) {
            if (category.getName().equals(name)) {
                return category;
            }
        }
        return null;
    }

    // n images aléatoires, toutes catégories confondues
    public List<Image> getRandomImages(int n) {
        List<Image> all = new ArrayList<>();
        for (ImageCategory category : categories) {
            all.addAll(category.getImages());
        }
        return pickRandom(all, n);
    }

    // n images aléatoires dans une catégorie
    public List<Image> getRandomImages(ImageCategory category, int n) {
        return pickRandom(new ArrayList<>(category.getImages()), n);
    }

    // Mélange puis garde les n premières
    private List<Image> pickRandom(List<Image> images, int n) {
        Collections.shuffle(images);
        return new ArrayList<>(images.subList(0, Math.min(n, images.size())));
    }
}