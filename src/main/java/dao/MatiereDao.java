package dao;


import model.Matiere;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MatiereDao {
    
    // Récupère uniquement les matières enseignées par un professeur spécifique
    public List<Matiere> getMatieresParProfesseur(int idProf) {
        List<Matiere> matieres = new ArrayList<>();
        String sql = "SELECT m.id_matiere, m.nom_matiere FROM matieres m " +
                     "JOIN prof_matiere pm ON m.id_matiere = pm.id_matiere " +
                     "WHERE pm.id_prof = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, idProf);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                matieres.add(new Matiere(rs.getInt("id_matiere"), rs.getString("nom_matiere")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return matieres;
    }
    
 // Récupérer toutes les matières (Pour l'administrateur)
    public List<Matiere> getToutesLesMatieres() {
        List<Matiere> matieres = new ArrayList<>();
        String sql = "SELECT * FROM matieres ORDER BY id_matiere";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                matieres.add(new Matiere(rs.getInt("id_matiere"), rs.getString("nom_matiere")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return matieres;
    }

    // Ajouter une nouvelle matière
    public boolean ajouterMatiere(String nomMatiere) {
        String sql = "INSERT INTO matieres (nom_matiere) VALUES (?)";
        boolean succes = false;
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, nomMatiere);
            int resultat = ps.executeUpdate();
            succes = resultat > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return succes;
    }
    
    
 // Mettre à jour les matières assignées à un professeur
    public boolean mettreAJourMatieresProfesseur(int idProf, String[] idMatieres) {
        boolean succes = false;
        
        try (Connection conn = DBConnection.getConnection()) {
            // Début de la transaction
            conn.setAutoCommit(false); 
            
            // 1. On retire toutes les matières actuelles de ce professeur
            String sqlDelete = "DELETE FROM prof_matiere WHERE id_prof = ?";
            try (PreparedStatement psDelete = conn.prepareStatement(sqlDelete)) {
                psDelete.setInt(1, idProf);
                psDelete.executeUpdate();
            }
            
            // 2. On insère les nouvelles matières cochées dans le formulaire
            if (idMatieres != null && idMatieres.length > 0) {
                String sqlInsert = "INSERT INTO prof_matiere (id_prof, id_matiere) VALUES (?, ?)";
                try (PreparedStatement psInsert = conn.prepareStatement(sqlInsert)) {
                    for (String idMatiereStr : idMatieres) {
                        psInsert.setInt(1, idProf);
                        psInsert.setInt(2, Integer.parseInt(idMatiereStr));
                        psInsert.addBatch(); // On prépare un lot d'insertions
                    }
                    psInsert.executeBatch(); // On exécute le lot d'un coup
                }
            }
            
            // On valide la transaction
            conn.commit();
            succes = true;
            
        } catch (SQLException e) {
            System.out.println("Erreur lors de l'assignation des matières.");
            e.printStackTrace();
        }
        
        return succes;
    }
    
 // Supprimer une matière (et ses dépendances dans prof_matiere et notes)
    public boolean supprimerMatiere(int idMatiere) {
        boolean succes = false;
        
        // Ordre de suppression crucial pour respecter les contraintes de clés étrangères
        String sqlDeleteProfMatiere = "DELETE FROM prof_matiere WHERE id_matiere = ?";
        String sqlDeleteNotes = "DELETE FROM notes WHERE id_matiere = ?";
        String sqlDeleteMatiere = "DELETE FROM matieres WHERE id_matiere = ?";
        
        try (Connection conn = DBConnection.getConnection()) {
            // Début de la transaction
            conn.setAutoCommit(false);
            
            try (PreparedStatement psPM = conn.prepareStatement(sqlDeleteProfMatiere);
                 PreparedStatement psNotes = conn.prepareStatement(sqlDeleteNotes);
                 PreparedStatement psM = conn.prepareStatement(sqlDeleteMatiere)) {
                
                // 1. On détache la matière de tous les professeurs
                psPM.setInt(1, idMatiere);
                psPM.executeUpdate();
                
                // 2. On supprime toutes les notes associées à cette matière
                psNotes.setInt(1, idMatiere);
                psNotes.executeUpdate();
                
                // 3. Enfin, on supprime la matière elle-même
                psM.setInt(1, idMatiere);
                int resultat = psM.executeUpdate();
                
                // Validation de la transaction
                conn.commit();
                succes = resultat > 0;
                
            } catch (SQLException e) {
                // En cas de pépin, on annule tout pour ne pas corrompre la base
                conn.rollback();
                System.out.println("Erreur SQL : Annulation de la suppression de la matière.");
                e.printStackTrace();
            } finally {
                conn.setAutoCommit(true);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return succes;
    }
    
}