package modele;


import java.util.Stack;

public class Joueur {
    private String nom;
    Position position;
    private Stack<Tresor> tresors;


    public Joueur(String nom, int x, int y) {
        this.nom = nom;
        position = new Position(x, y);
        this.tresors = new Stack<>();
    }

    public String getNom() {
        return nom;
    }

    public int getX() {
        return position.getX();
    }

    public int getY() {
        return position.getY();
    }

    public void deplacer(int x, int y) {
        position.setX(x);
        position.setY(y);
        notifyObservers();
    }


     public void assignerTresors(Stack<Tresor> tresors) {
        this.tresors.addAll(tresors);
    }

    public Tresor getTresors() {
        return this.tresors.peek();
    }

    public void retirerTresor() {
        this.tresors.pop();
    }
}