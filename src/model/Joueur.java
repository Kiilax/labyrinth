package model;

import java.util.ArrayList;
import java.util.Stack;

public class Joueur {
    private final String nom;
    private final Position position;
    private final Stack<Tresor> tresors;
    private final ArrayList<JoueurObserver> observers = new ArrayList<>();

    public Joueur(String nom, Stack<Tresor> tresors, Position position) {
        this.nom = nom;
        this.position = position;
        this.tresors = tresors;
    }

    public void addObserver(JoueurObserver observer) {
        observers.add(observer);
    }

    private void notifyObservers() {
        for (JoueurObserver observer : observers) {
            observer.update();
        }
    }

    public String getNom() {
        return nom;
    }

    public Position getPosition() {
        return position;
    }

    public void deplacer(Direction direction) {
        position.updatePosition(direction);
        notifyObservers();
    }

    public Tresor getTresorActuel() {
        return this.tresors.peek();
    }

    public void ramasserTresor() {
        this.tresors.pop();
    }
}