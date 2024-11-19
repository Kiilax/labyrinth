@startuml
' MODELE : Gère la logique jeu et données 
class Jeu {
    ' Classe principale la partie'
    - Plateau plateau
    - List<Joueur> joueurs
    - List<Objectif> objectifs
    - Tuile tuileSupplementaire
    + initialiserPartie()
    + jouerTour()
    + detecterFinPartie()
    + peutSeDeplacer(joueur: Joueur, direction: Direction): boolean
    + calculerNouvellePosition(position: Position, direction: Direction): Position
}

class Plateau {
    ' Singleton représentant la grille'
    - static Plateau instance
    - Tuile[][] grille
    + getInstance(): Plateau
    + placerTuiles(strategy: PlacementStrategy)
    + placerObjectifs(strategy: ObjectifPlacementStrategy)
    + pousserLigneOuColonne(ligneOuColonne: int, direction: Direction)
    + getTuile(position: Position): Tuile
}

class Tuile {
    ' Représente tuile son type et connexions'
    - TypeTuile type
    - Orientation orientation
    - boolean[] connexions 'haut, droite, bas, gauche'
    + faireTourner(sens: SensRotation)
    + estConnecte(autreTuile: Tuile, direction: Direction): boolean
}

class Joueur {
    ' Représente un joueur avec sa position et ses objectifs'
    - String nom
    - Position position
    - List<Objectif> objectifsRestants
    + seDeplacer(nouvellePosition: Position)
}

class Position {
    ' Représente une position sur plateau (x, y)'
    - int x
    - int y
    + equals(obj: Object): boolean
    + toString(): String
}

enum TypeTuile { Angle, Droite, T }
enum SensRotation { Horaire, Antihoraire }
enum Direction { HAUT, DROITE, BAS, GAUCHE }

class Objectif {
    ' Représente un objectif à atteindre sur le plateau'
    - Position position
    - Joueur possesseur
}

' VUE : Gère l'affichage et l'interface graphique'
class GameWindow {
    ' Fenêtre principale avec le plateau et les boutons'
    - PlateauView plateauView
    - JButton boutonFin
    + afficherFenetre()
}

class PlateauView extends JPanel {
    ' Panel custom  afficher le plateau et  joueurs'
    - Plateau plateau
    - List<Joueur> joueurs
    + paintComponent(Graphics g)
    + mettreAJour(Plateau plateau, List<Joueur> joueurs)
}

' CONTROLEUR : Gère  interactions utilisateur'
class ControleurJeu implements KeyListener {
    ' Gère les événements clavier  joueurs et actions'
    - Jeu jeu
    - PlateauView vue
    + keyPressed(KeyEvent e)
    + gererDeplacementJoueur(joueur: Joueur, direction: Direction)
    + gererFinPartie()
}

' Relations'
Jeu *-- Plateau
Jeu *-- Joueur
Jeu *-- Objectif
Plateau *-- Tuile
Plateau *-- Position
Plateau *-- PlacementStrategy
Plateau *-- ObjectifPlacementStrategy
Tuile *-- TypeTuile
Tuile *-- SensRotation
Joueur *-- Position
ControleurJeu *-- Jeu
ControleurJeu *-- PlateauView
GameWindow *-- PlateauView
GameWindow *-- JButton
@enduml
