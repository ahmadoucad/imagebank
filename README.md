# ImageBank

**Auteur :** Cheikh Ahmadou DIOP – Master 2 SD, parcours SIME – Université de Rouen Normandie

## Architecture

Application Jakarta EE (Servlet, JSP, CDI) organisée en **MVC** avec un **Front Controller** et le patron **Command**.

- `controller/FrontController` : servlet unique ; charge les images au démarrage, exécute la commande choisie, puis transfère vers la vue.
- `command/` : `RandomGalleryCommand` (50 images aléatoires) et `CustomGalleryCommand` (formulaire, galerie ou erreur), choisies par une méthode producer CDI (`CommandProducer`, qualifier `@Selected`).
- `service/GalleryService` : logique métier et contrôle des paramètres.
- `model/` : `Image`, `ImageCategory`, `ImageBank` (bean `@ApplicationScoped`).
- `webapp/WEB-INF/views/` : vues `gallery.jsp`, `custom.jsp`, `error.jsp`.

Le WAR prêt au déploiement se trouve dans `target/imagebank.war`.
