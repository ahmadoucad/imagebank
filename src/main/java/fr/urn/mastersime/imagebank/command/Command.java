package fr.urn.mastersime.imagebank.command;

import jakarta.servlet.http.HttpServletRequest;

// Patron Command : chaque commande traite la requête et renvoie la vue à afficher
public abstract class Command {

    public abstract String process(HttpServletRequest request);
}