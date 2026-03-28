package controller;

import dao.UtilisateurDao;
import model.Utilisateur;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/ajouter_professeur")
public class AjouterProfesseurServlet extends HttpServlet {
    
    // On réutilise le DAO existant !
    private UtilisateurDao utilisateurDao = new UtilisateurDao();

    // Affiche le formulaire d'ajout
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        Utilisateur admin = (Utilisateur) session.getAttribute("utilisateurActif");
        
        if (admin == null || !"ADMIN".equals(admin.getRole())) {
            response.sendRedirect(request.getContextPath() + "/index.jsp");
            return;
        }

        request.getRequestDispatcher("/WEB-INF/views/ajouter_professeur.jsp").forward(request, response);
    }

    // Traite la soumission du formulaire
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        Utilisateur admin = (Utilisateur) session.getAttribute("utilisateurActif");
        
        if (admin == null || !"ADMIN".equals(admin.getRole())) {
            response.sendRedirect(request.getContextPath() + "/index.jsp");
            return;
        }

        // Récupération des données du formulaire
        String nom = request.getParameter("nom");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        
        // On crée l'objet utilisateur en forçant le rôle "PROFESSEUR"
        Utilisateur nouveauProf = new Utilisateur();
        nouveauProf.setNom(nom);
        nouveauProf.setEmail(email);
        nouveauProf.setMotDePasse(password);
        nouveauProf.setRole("PROFESSEUR");
        
        // Insertion en base de données (utilise la méthode déjà créée !)
        utilisateurDao.ajouterUtilisateur(nouveauProf);
        
        // Redirection vers la liste des professeurs
        response.sendRedirect(request.getContextPath() + "/admin_professeurs");
    }
}