package model;

import java.util.ArrayList;
import java.util.Stack;

public class Joueur {
    private final String nom;
    private final Position position;
    private final Stack<Tresor> tresors;
    private final ArrayList<PlateauObserver> observers = new ArrayList<>();

    public Joueur(String nom, Stack<Tresor> tresors, Position position) {
        this.nom = nom;
        this.position = position;
        this.tresors = tresors;
    }

    public void addObserver(PlateauObserver observer) {
        observers.add(observer);
        notifyObservers(null);
    }

    private void notifyObservers(Position oldPosition) {
        for (PlateauObserver observer : observers) {
            observer.updatePlayerPosition(oldPosition, position, nom);
        }
    }

    public String getNom() {
        return nom;
    }

    public Position getPosition() {
        return position;
    }

    public void deplacer(Direction direction) {
        Position oldPosition = new Position(position.getLigne(), position.getColonne());
        position.updatePosition(direction);
        notifyObservers(oldPosition);
    }

    public Tresor getTresorActuel() {
        return this.tresors.peek();
    }

    public void ramasserTresor() {
        this.tresors.pop();
    }
}