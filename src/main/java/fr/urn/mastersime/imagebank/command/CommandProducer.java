package fr.urn.mastersime.imagebank.command;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.context.RequestScoped;
import jakarta.enterprise.inject.Produces;
import jakarta.inject.Inject;
import jakarta.servlet.http.HttpServletRequest;

// Méthode producer : choisit la commande selon le paramètre "page" de la requête
// (page=select : formulaire, page=custom : formulaire soumis, sinon : mode aléatoire)
@ApplicationScoped
public class CommandProducer {

    @Inject
    private RandomGalleryCommand randomGalleryCommand;

    @Inject
    private CustomGalleryCommand customGalleryCommand;

    // @RequestScoped : la commande est choisie à nouveau pour chaque requête
    @Produces
    @Selected
    @RequestScoped
    public Command getCommand(HttpServletRequest request) {
        String page = request.getParameter("page");
        if ("select".equals(page) || "custom".equals(page)) {
            return customGalleryCommand;
        }
        return randomGalleryCommand;
    }
}
