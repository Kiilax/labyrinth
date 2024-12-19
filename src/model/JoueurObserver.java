package model;

public interface JoueurObserver {
    void updateTresor(Tresor tresor, String nom, int tresorObtenus, int tresorsRestants);
}
