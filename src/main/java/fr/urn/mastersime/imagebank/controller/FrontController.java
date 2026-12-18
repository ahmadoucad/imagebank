package fr.urn.mastersime.imagebank.controller;

import fr.urn.mastersime.imagebank.command.Command;
import fr.urn.mastersime.imagebank.command.Selected;
import fr.urn.mastersime.imagebank.service.GalleryService;
import jakarta.inject.Inject;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

// Front Controller : unique servlet, associée à l'URL de base ("")
@WebServlet("")
public class FrontController extends HttpServlet {

    private static final String IMAGES_FOLDER = "/images";
    private static final String VIEWS_FOLDER = "/WEB-INF/views/";

    // Dépendances injectées par CDI
    @Inject
    private GalleryService galleryService;

    @Inject
    @Selected
    private Command command;

    // Au chargement : lecture du dossier webapp/images via getRealPath()
    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        String imagesRealPath = getServletContext().getRealPath(IMAGES_FOLDER);
        galleryService.loadImages(imagesRealPath, "images");
    }

    // Délégation à la commande, puis transfert vers la vue renvoyée
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String view = command.process(request);
        RequestDispatcher dispatcher = request.getRequestDispatcher(VIEWS_FOLDER + view);
        dispatcher.forward(request, response);
    }
}