package modele;

public class Joueur extends Observable {
    private String nom;
    private int x;
    private int y;
    private int objectifsTrouves;

    public Joueur(String nom, int x, int y) {
        this.nom = nom;
        this.x = x;
        this.y = y;
        this.objectifsTrouves = 0;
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
        notifyObservers(); // Notifier les observateurs
    }

    public void incrementerObjectifs() {
        objectifsTrouves++;
        notifyObservers();
    }
}