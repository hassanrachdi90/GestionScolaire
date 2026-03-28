package model;

public class Matiere {
    private int idMatiere;
    private String nomMatiere;

    // Constructeur vide (nécessaire pour la norme JavaBean)
    public Matiere() {
    }

    // Constructeur avec paramètres pour faciliter la création d'objets
    public Matiere(int idMatiere, String nomMatiere) {
        this.idMatiere = idMatiere;
        this.nomMatiere = nomMatiere;
    }

    // --- Getters et Setters ---

    public int getIdMatiere() {
        return idMatiere;
    }

    public void setIdMatiere(int idMatiere) {
        this.idMatiere = idMatiere;
    }

    public String getNomMatiere() {
        return nomMatiere;
    }

    public void setNomMatiere(String nomMatiere) {
        this.nomMatiere = nomMatiere;
    }
}