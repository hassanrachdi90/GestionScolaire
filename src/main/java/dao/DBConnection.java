package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    
    // Configuration exacte selon votre instance Oracle
    private static final String URL = "jdbc:oracle:thin:@localhost:1521/FREEPDB1";
    private static final String USER = "SYSTEM";
    private static final String PASSWORD = "HR1990"; 

    public static Connection getConnection() {
        Connection connection = null;
        try {
            // Chargement du pilote JDBC Oracle
            Class.forName("oracle.jdbc.driver.OracleDriver");
            
            // Établissement de la connexion
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
            
            // Message de confirmation utile pour le débogage dans la console
            System.out.println("Connexion à FREEPDB1 réussie avec l'utilisateur SYSTEM !");
            
        } catch (ClassNotFoundException e) {
            System.out.println("Erreur : Le driver Oracle JDBC est introuvable.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Erreur : Impossible de se connecter à la base de données.");
            e.printStackTrace();
        }
        return connection;
    }
}