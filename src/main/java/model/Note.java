package model;


public class Note {
    private int idNote;
    private int idEtudiant;
    private int idMatiere;
    private double valeur;
    private String appreciation;
    private String nomMatiere; 
    public Note() {}

    public Note(int idNote, int idEtudiant, int idMatiere, double valeur, String appreciation) {
        this.idNote = idNote;
        this.idEtudiant = idEtudiant;
        this.idMatiere = idMatiere;
        this.valeur = valeur;
        this.appreciation = appreciation;
    }

    // Getters et Setters
    public int getIdNote() { return idNote; }
    public void setIdNote(int idNote) { this.idNote = idNote; }
    public int getIdEtudiant() { return idEtudiant; }
    public void setIdEtudiant(int idEtudiant) { this.idEtudiant = idEtudiant; }
    public int getIdMatiere() { return idMatiere; }
    public void setIdMatiere(int idMatiere) { this.idMatiere = idMatiere; }
    public double getValeur() { return valeur; }
    public void setValeur(double valeur) { this.valeur = valeur; }
    public String getAppreciation() { return appreciation; }
    public void setAppreciation(String appreciation) { this.appreciation = appreciation; }
    public String getNomMatiere() { return nomMatiere; }
    public void setNomMatiere(String nomMatiere) { this.nomMatiere = nomMatiere; }
}