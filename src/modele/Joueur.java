package modele;

import java.util.ArrayList;
import java.util.Stack;

public class Joueur {
    private String nom;
    Position position;
    private Stack<Tresor> tresors;
    private ArrayList<Observer> observers = new ArrayList<>();

    public Joueur(String nom, int x, int y) {
        this.nom = nom;
        position = new Position(x, y);
        this.tresors = new Stack<>();
    }

    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    private void notifyObservers() {
        for (Observer observer : observers) {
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

    public void assignerTresors(Stack<Tresor> tresors) {
        this.tresors.addAll(tresors);
    }

    public Tresor getTresorActuel() {
        return this.tresors.peek();
    }

    public void tresorSuivant() {
        this.tresors.pop();
    }
}