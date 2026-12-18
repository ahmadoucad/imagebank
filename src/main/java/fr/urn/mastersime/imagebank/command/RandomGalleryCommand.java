package fr.urn.mastersime.imagebank.command;

import fr.urn.mastersime.imagebank.service.GalleryService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.servlet.http.HttpServletRequest;

// Mode aléatoire : 50 images puis vue gallery.jsp
@ApplicationScoped
public class RandomGalleryCommand extends Command {

    @Inject
    private GalleryService galleryService;

    @Override
    public String process(HttpServletRequest request) {
        request.setAttribute("images", galleryService.getRandomGallery());
        return "gallery.jsp";
    }
}
