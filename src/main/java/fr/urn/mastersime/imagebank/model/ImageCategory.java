package fr.urn.mastersime.imagebank.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

// Une catégorie : son nom et ses images
public class ImageCategory implements Serializable {

    private String name;
    private List<Image> images = new ArrayList<>();

    // Constructeur par défaut 
    public ImageCategory() {
    }

    public ImageCategory(String name) {
        this.name = name;
    }

    // Ajout d'une image dans la catégorie
    public void addImage(Image image) {
        images.add(image);
    }

    // Getters / setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Image> getImages() {
        return images;
    }

    public int getSize() {
        return images.size();
    }
}