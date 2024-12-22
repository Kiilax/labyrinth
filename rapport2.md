# Rapport

Nous avons respecté les designs paterns choisis dans le premier rendu (MVC, Observer, Template, Factory). Le code est entièrement fonctionnel.
Le Controler permet d'instancier le Model et View, il appelle les méthode de la classe Jeu dès qu'on bouton est pressé dans la fenêtre du jeu.

Si nous avions eu plus de temps nous aurions pu simplifier le code de génération du plateau et nous aurions pu créer une classe qui étend JLabel pour chaque tuile du plateau pour éviter d'avoir autant de méthodes dans PlateauPanel. Nous aurions aussi revu la gestion de redémarrage d'une partie pour tout reinitialiser plutot que de créer une nouvelle instance de Jeu.
