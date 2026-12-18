package fr.urn.mastersime.imagebank.service;

// Erreur métier : son message est affiché par error.jsp
public class GalleryException extends Exception {

    public GalleryException(String message) {
        super(message);
    }
}