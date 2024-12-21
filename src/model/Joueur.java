package model;

import java.util.ArrayList;
import java.util.Stack;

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

    public void addPlateauObserver(PlateauObserver observer) {
        observersP.add(observer);
        notifyPlateauObservers(null);
    }

    public void addJoueursObserver(JoueurObserver observer) {
        observersJ.add(observer);
    }

    public void notifyJoueurObservers() {
        for (JoueurObserver observer : observersJ) {
            observer.updateTresor(getTresorActuel(), nom, getTresorObtenus(), getTresorsRestants());
        }
    }

    private void notifyPlateauObservers(Position oldPosition) {
        for (PlateauObserver observer : observersP) {
            observer.updatePlayerPosition(oldPosition, position, nom);
        }
    }

    public void deplacer(Direction direction) {
        Position oldPosition = new Position(position.getLigne(), position.getColonne());
        position.updatePosition(direction);
        notifyPlateauObservers(oldPosition);
    }

    public String getNom() {
        return nom;
    }

    public Position getPosition() {
        return position;
    }

    public Position getPositionInitiale() {
        return positionInitiale;
    }

    public Tresor getTresorActuel() {
        if (!tresors.empty())
            return this.tresors.peek();
        return null;
    }

    public void ramasserTresor() {
        if (!tresors.empty())
            this.tresors.pop();
    }

    public int getTresorsRestants() {
        return tresors.size();
    }

    public int getTresorObtenus() {
        return 6 - tresors.size();
    }
}