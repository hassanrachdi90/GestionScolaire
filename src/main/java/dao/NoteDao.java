package dao;

import model.Note;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class NoteDao {

    // Récupérer le bulletin d'un étudiant spécifique
    public List<Note> getNotesParEtudiant(int idEtudiant) {
        List<Note> bulletin = new ArrayList<>();
        // Jointure pour récupérer le nom de la matière en même temps que la note
        String sql = "SELECT n.id_note, n.valeur, n.appreciation, m.nom_matiere " +
                     "FROM notes n " +
                     "JOIN matieres m ON n.id_matiere = m.id_matiere " +
                     "WHERE n.id_etudiant = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, idEtudiant);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                Note note = new Note();
                note.setIdNote(rs.getInt("id_note"));
                note.setValeur(rs.getDouble("valeur"));
                note.setAppreciation(rs.getString("appreciation"));
                note.setNomMatiere(rs.getString("nom_matiere")); // Attribut ajouté dans le modèle
                bulletin.add(note);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return bulletin;
    }
    
 // Méthode pour ajouter une nouvelle note
    public boolean ajouterNote(Note note) {
        String sql = "INSERT INTO notes (id_etudiant, id_matiere, valeur, appreciation) VALUES (?, ?, ?, ?)";
        boolean ligneAjoutee = false;
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, note.getIdEtudiant());
            ps.setInt(2, note.getIdMatiere());
            ps.setDouble(3, note.getValeur());
            ps.setString(4, note.getAppreciation());
            
            int resultat = ps.executeUpdate();
            ligneAjoutee = resultat > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return ligneAjoutee;
    }
}