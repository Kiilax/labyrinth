package modele;

import java.util.ArrayList;
import java.util.List;

public class Joueur extends Observable {
    private String nom;
    private int x;
    private int y;
    private int TresorTrouves;
    private List<String> tresors;

    public Joueur(String nom, int x, int y) {
        this.nom = nom;
        this.x = x;
        this.y = y;
        this.TresorTrouves = 0;
        this.tresors = new ArrayList<>();
    }

    public String getNom() {
        return nom;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void deplacer(int x, int y) {
        this.x = x;
        this.y = y;
        notifyObservers();
    }

    public void incrementerObjectifs() {
        TresorTrouves++;
        notifyObservers();
    }

    public void assignerTresors(List<String> tresors) { // A METTRE DANS LE CONSTRUCTEUR
        this.tresors.addAll(tresors);
    }

    public List<String> getTresors() { // POURQUOI RETOURNER TOUTE LA LISTE ?
        return tresors;
    }

    public void retirerTresor(String tresor) {
        tresors.remove(tresor);
    }
}