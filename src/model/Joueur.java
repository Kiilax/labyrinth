package model;

import java.util.*;

public class Joueur {
    private final String nom;
    private final Position position;
    private final Position positionInitiale;
    private final Stack<Tresor> tresors;

    private final ArrayList<PlateauObserver> observersP = new ArrayList<>();
    private final ArrayList<JoueurObserver> observersJ = new ArrayList<>();

    public Joueur(String nom, Stack<Tresor> tresors, Position position) {
        this.nom = nom;
        this.positionInitiale = new Position(position.getLigne(), position.getColonne());
        this.position = position;
        this.tresors = tresors;
    }

    /**
     * Ajoute un observateur de plateau
     * 
     * @param observer Observateur de plateau
     */
    public void addPlateauObserver(PlateauObserver observer) {
        observersP.add(observer);
        notifyPlateauObservers(null);
    }

    /**
     * Ajoute un observateur de joueur
     * 
     * @param observer Observateur de joueur
     */
    public void addJoueursObserver(JoueurObserver observer) {
        observersJ.add(observer);
    }

    /**
     * Notifie les observateurs de joueur
     */
    public void notifyJoueurObservers() {
        for (JoueurObserver observer : observersJ) {
            observer.updateTresor(getTresorActuel(), nom, getTresorObtenus(), getTresorsRestants());
        }
    }

    /**
     * Notifie les observateurs de plateau avec la nouvelle position du joueur et
     * son nom
     * 
     * @param oldPosition Ancienne position du joueur
     */
    private void notifyPlateauObservers(Position oldPosition) {
        for (PlateauObserver observer : observersP) {
            observer.updatePlayerPosition(oldPosition, position, nom);
        }
    }

    /**
     * Déplace le joueur dans la direction donnée
     * 
     * @param direction Direction du déplacement
     */
    public void deplacer(Direction direction) {
        Position oldPosition = new Position(position.getLigne(), position.getColonne());
        position.updatePosition(direction);
        notifyPlateauObservers(oldPosition);
    }

    /**
     * Récupère le nom du joueur
     * 
     * @return Le nom du joueur
     */
    public String getNom() {
        return nom;
    }

    /**
     * Récupère la position du joueur
     * 
     * @return La position du joueur
     */
    public Position getPosition() {
        return position;
    }

    /**
     * Récupère la position initiale du joueur
     * 
     * @return La position initiale du joueur
     */
    public Position getPositionInitiale() {
        return positionInitiale;
    }

    /**
     * Récupère le trésor actuel du joueur
     * 
     * @return Le trésor actuel du joueur
     */
    public Tresor getTresorActuel() {
        if (!tresors.empty())
            return this.tresors.peek();
        return null;
    }

    /**
     * Ramasse le trésor actuel du joueur
     */
    public void ramasserTresor() {
        if (!tresors.empty())
            this.tresors.pop();
    }

    /**
     * Récupère le nombre de trésors restants
     * 
     * @return Le nombre de trésors restants
     */
    public int getTresorsRestants() {
        return tresors.size();
    }

    /**
     * Récupère le nombre de trésors obtenus
     * 
     * @return Le nombre de trésors obtenus
     */
    public int getTresorObtenus() {
        return 6 - tresors.size();
    }
}