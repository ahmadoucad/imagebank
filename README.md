# ImageBank

Auteur : Cheikh Ahmadou DIOP, Master 2 SD, parcours SIME, Université de Rouen Normandie.

## Architecture

Application Jakarta EE (Servlet, JSP, CDI) en MVC avec un Front Controller et le patron Command.

- controller : FrontController, la servlet unique qui reçoit toutes les requêtes et transfère vers la bonne vue
- command : RandomGalleryCommand (50 images aléatoires) et CustomGalleryCommand (galerie par catégorie), choisies par la méthode producer CommandProducer
- service : GalleryService, qui contrôle les paramètres et récupère les images
- model : Image, ImageCategory et ImageBank
- vues : gallery.jsp, custom.jsp et error.jsp

Le WAR se trouve dans target/imagebank.war
