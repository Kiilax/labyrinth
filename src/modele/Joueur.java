package modele;

import java.util.ArrayList;
import java.util.Stack;

public class Joueur {
    private String nom;
    Position position;
    private Stack<Tresor> tresors;
    private ArrayList<JoueurObserver> observers = new ArrayList<>();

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

    public void deplacer(int x, int y) {
        position.setX(x);
        position.setY(y);
        notifyObservers();
    }

    public Tresor getTresorActuel() {
        return this.tresors.peek();
    }

    public void ramasserTresor() {
        this.tresors.pop();
    }
}