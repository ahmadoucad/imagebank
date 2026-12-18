package fr.urn.mastersime.imagebank.model;

import java.io.Serializable;

// Une image : son nom et son chemin relatif au dossier webapp
public class Image implements Serializable {

    private String name;
    private String path;

    // Constructeur par défaut 
    public Image() {
    }

    public Image(String name, String path) {
        this.name = name;
        this.path = path;
    }

    // Getters / setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }
}
