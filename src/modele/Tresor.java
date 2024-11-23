package modele;


public class Tresor {
    private String nom;
    private Position position;

    public Tresor(String nom, Position position) {
        this.nom = nom;
        this.position = position;
    }

    public String getNom() {
        return nom;
    }

    public Position getPosition() {
        return position;
    }

    @Override
    public String toString() {
        return "Trésor{" + "nom='" + nom + '\'' + ", position=" + position + '}';
    }
}
