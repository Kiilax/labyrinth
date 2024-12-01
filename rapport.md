# Rapport

## UML

### model

- L'uml est fini pour les classes et relations de ce package. Il représente 90% de son code source.

### view

- La logique de fonctionnement des classes de view n'est pas encore codée, donc pas encore totalement représentée dans l'uml. Mais l'idée sera d'avoir un panel par controler qu'on regroupera dans une fenetre JFrame.

### controler

- Le package du controler est vide pour le moment car nous n'avons pas encore trouvé la pertinence d'une classe controler. Une fois que l'affichage sera fait et que view recevra les demandes de l'utilisateur, nous aurons besoin de ce package pour manipuler les données du model en fonction.

## Design Patterns

### MVC

- MVC semble être un bon choix (et est de toutes façons obligatoire) comme notre projet est assez conséquent. Le view s'occupera de Java Swing, le model de la logique du jeu et le controler de la communication entre les deux.

### Observer

- Dans notre contexte où le jeu repose sur le fait de mettre à jour l'affichage en fonction du changement d'état des positions des joueurs et des tuiles, Observer semblait être une nécessité pour faire communiquer le package view et model.

### Factory

- Nous avons utilisé le pattern Factory pour la création des tuiles. En effet, les tuiles sont créées en fonction de leur type et de leur position. La factory permet de créer une tuile en fonction de ces paramètres.

### Template

- Nous avons utilisé le design pattern Template pour la création des tuiles car chaque type de tuile a une méthode de création différente. La méthode de création est donc définie dans la classe mère et implémentée dans les classes filles.

## Code

- L'ensemble du model est codé. Il faudra rajouter des méthodes d'uptade pour les observers.
- Tout le view est encore à faire. Pour le moment on a simplement un affichage console qui permet d'avoir une vue d'ensemble du jeu et nous permet de savoir si la logique du jeu fonctionne et on a un affichage swing qui s'occupe s'implement de créer un labyrinthe aléatoirement sans prendre en compte le model.
- Il y a une classe Controler mais elle est actuellement obsolète (c'est pour ça que tout est en commentaire dedans), elle nous servait pour les premiers tests. Le Controler prendra son sens une fois l'affichage fait.
