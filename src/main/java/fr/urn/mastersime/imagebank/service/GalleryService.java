package fr.urn.mastersime.imagebank.service;

import fr.urn.mastersime.imagebank.model.Image;
import fr.urn.mastersime.imagebank.model.ImageBank;
import fr.urn.mastersime.imagebank.model.ImageCategory;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import java.util.List;

// Service appelé par les commandes : seul point d'accès à la banque d'images
@ApplicationScoped
public class GalleryService {

    public static final int RANDOM_SIZE = 50;

    // Dépendance injectée par CDI
    @Inject
    private ImageBank imageBank;

    // Chargement de la banque (appelé à l'init du FrontController)
    public void loadImages(String imagesRealPath, String imagesWebPath) {
        imageBank.load(imagesRealPath, imagesWebPath);
    }

    // Mode aléatoire : 50 images toutes catégories confondues
    public List<Image> getRandomGallery() {
        return imageBank.getRandomImages(RANDOM_SIZE);
    }

    // Liste des catégories (pour le formulaire)
    public List<ImageCategory> getCategories() {
        return imageBank.getCategories();
    }

    // Mode personnalisé : vérifie les paramètres puis renvoie n images de la catégorie
    public List<Image> getCustomGallery(String categoryName, String number) throws GalleryException {
        if (categoryName == null || categoryName.isBlank()) {
            throw new GalleryException("No category selected");
        }
        ImageCategory category = imageBank.getCategory(categoryName);
        if (category == null) {
            throw new GalleryException("Unknown category (category given: " + categoryName + ")");
        }
        int n;
        try {
            n = Integer.parseInt(number);
        } catch (NumberFormatException e) {
            throw new GalleryException("Invalid number of images requested (number given: " + number + ")");
        }
        if (n <= 0) {
            throw new GalleryException("Invalid number of images requested (number given: " + n + ")");
        }
        if (n > category.getSize()) {
            throw new GalleryException("Not enough images in category " + categoryName + " ("
                    + category.getSize() + " available, number given: " + n + ")");
        }
        return imageBank.getRandomImages(category, n);
    }
}
