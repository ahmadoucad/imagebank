package fr.urn.mastersime.imagebank.command;

import fr.urn.mastersime.imagebank.service.GalleryException;
import fr.urn.mastersime.imagebank.service.GalleryService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.servlet.http.HttpServletRequest;

// Mode personnalisé : formulaire, puis galerie ou erreur
@ApplicationScoped
public class CustomGalleryCommand extends Command {

    @Inject
    private GalleryService galleryService;

    @Override
    public String process(HttpServletRequest request) {
        String category = request.getParameter("category");
        String number = request.getParameter("number");

        // Pas encore de saisie : on affiche le formulaire
        if (category == null && number == null) {
            request.setAttribute("categories", galleryService.getCategories());
            return "custom.jsp";
        }

        // Saisie reçue : galerie si tout va bien, sinon page d'erreur
        try {
            request.setAttribute("images", galleryService.getCustomGallery(category, number));
            return "gallery.jsp";
        } catch (GalleryException e) {
            request.setAttribute("error", e.getMessage());
            return "error.jsp";
        }
    }
}
