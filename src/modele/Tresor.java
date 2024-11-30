package modele;


public class Tresor {
    private String nom;

    public Tresor(String nom) {
        this.nom = nom;
 
    }

    public String getNom() {
        return nom;
    }

    @Override
    public String toString() {
        return "Trésor{" + "nom='" + nom + '}';
    }
}
