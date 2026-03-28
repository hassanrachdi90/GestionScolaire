package dao;

import model.Utilisateur;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UtilisateurDao {

    // Méthode pour l'authentification
    public Utilisateur authentifier(String email, String motDePasse) {
        Utilisateur user = null;
        String sql = "SELECT * FROM utilisateurs WHERE email = ? AND mot_de_passe = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, email);
            ps.setString(2, motDePasse);
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                user = new Utilisateur();
                user.setId(rs.getInt("id_utilisateur"));
                user.setNom(rs.getString("nom"));
                user.setEmail(rs.getString("email"));
                user.setRole(rs.getString("role"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return user;
    }

    // Méthode pour l'Administrateur : Récupérer tous les étudiants
    public List<Utilisateur> getTousLesEtudiants() {
        List<Utilisateur> etudiants = new ArrayList<>();
        String sql = "SELECT * FROM utilisateurs WHERE role = 'ETUDIANT'";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                Utilisateur e = new Utilisateur(
                    rs.getInt("id_utilisateur"),
                    rs.getString("nom"),
                    rs.getString("email"),
                    rs.getString("role")
                );
                etudiants.add(e);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return etudiants;
    }
    
 // Récupérer un utilisateur par son ID (utile pour afficher le nom de l'étudiant)
    public Utilisateur getUtilisateurParId(int id) {
        Utilisateur user = null;
        String sql = "SELECT * FROM utilisateurs WHERE id_utilisateur = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                user = new Utilisateur(
                    rs.getInt("id_utilisateur"),
                    rs.getString("nom"),
                    rs.getString("email"),
                    rs.getString("role")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return user;
    }
    
 // Méthode pour ajouter un nouvel utilisateur (Étudiant ou Professeur)
    public boolean ajouterUtilisateur(Utilisateur utilisateur) {
        String sql = "INSERT INTO utilisateurs (nom, email, mot_de_passe, role) VALUES (?, ?, ?, ?)";
        boolean succes = false;
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, utilisateur.getNom());
            ps.setString(2, utilisateur.getEmail());
            ps.setString(3, utilisateur.getMotDePasse());
            ps.setString(4, utilisateur.getRole());
            
            int resultat = ps.executeUpdate();
            succes = resultat > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return succes;
    }
    
 // Méthode pour mettre à jour les informations d'un étudiant
    public boolean modifierUtilisateur(Utilisateur utilisateur) {
        // On ne modifie que le nom et l'email pour des raisons de sécurité (le mot de passe se gère souvent à part)
        String sql = "UPDATE utilisateurs SET nom = ?, email = ? WHERE id_utilisateur = ?";
        boolean succes = false;
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, utilisateur.getNom());
            ps.setString(2, utilisateur.getEmail());
            ps.setInt(3, utilisateur.getId());
            
            int resultat = ps.executeUpdate();
            succes = resultat > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return succes;
    }
    
    
 // Méthode pour supprimer un utilisateur (et ses notes associées)
    public boolean supprimerUtilisateur(int id) {
        boolean succes = false;
        
        // Requêtes SQL
        String sqlSupprimerNotes = "DELETE FROM notes WHERE id_etudiant = ?";
        String sqlSupprimerUser = "DELETE FROM utilisateurs WHERE id_utilisateur = ?";
        
        try (Connection conn = DBConnection.getConnection()) {
            
            // 1. Désactiver l'auto-commit pour gérer la transaction manuellement
            conn.setAutoCommit(false);
            
            try (PreparedStatement psNotes = conn.prepareStatement(sqlSupprimerNotes);
                 PreparedStatement psUser = conn.prepareStatement(sqlSupprimerUser)) {
                
                // 2. On supprime d'abord les notes (les enfants)
                psNotes.setInt(1, id);
                psNotes.executeUpdate();
                
                // 3. On supprime ensuite l'utilisateur (le parent)
                psUser.setInt(1, id);
                int resultat = psUser.executeUpdate();
                
                // 4. Si tout s'est bien passé, on valide la transaction
                conn.commit();
                succes = resultat > 0;
                
            } catch (SQLException e) {
                // En cas d'erreur (ex: base de données déconnectée au milieu), on annule tout
                conn.rollback();
                System.out.println("Erreur lors de la suppression, annulation de la transaction.");
                e.printStackTrace();
            } finally {
                // On remet le comportement par défaut
                conn.setAutoCommit(true);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return succes;
    }
    
 // Méthode pour l'Administrateur : Récupérer tous les professeurs
    public List<Utilisateur> getTousLesProfesseurs() {
        List<Utilisateur> professeurs = new ArrayList<>();
        String sql = "SELECT * FROM utilisateurs WHERE role = 'PROFESSEUR'";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                Utilisateur p = new Utilisateur(
                    rs.getInt("id_utilisateur"),
                    rs.getString("nom"),
                    rs.getString("email"),
                    rs.getString("role")
                );
                professeurs.add(p);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return professeurs;
    }
    
    
 // Méthode générique pour rechercher des utilisateurs selon leur rôle (Étudiant ou Professeur)
    public List<Utilisateur> rechercherUtilisateurs(String motCle, String role) {
        List<Utilisateur> utilisateurs = new ArrayList<>();
        
        // On ajoute le rôle comme paramètre dynamique dans la requête SQL
        String sql = "SELECT * FROM utilisateurs WHERE role = ? AND (LOWER(nom) LIKE ? OR LOWER(email) LIKE ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            String recherchePattern = "%" + motCle.toLowerCase() + "%";
            
            // 1er point d'interrogation : le rôle (ex: "ETUDIANT" ou "PROFESSEUR")
            ps.setString(1, role);
            // 2ème et 3ème : le mot clé recherché
            ps.setString(2, recherchePattern);
            ps.setString(3, recherchePattern);
            
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    utilisateurs.add(new Utilisateur(
                        rs.getInt("id_utilisateur"),
                        rs.getString("nom"),
                        rs.getString("email"),
                        rs.getString("role")
                    ));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return utilisateurs;
    }
}