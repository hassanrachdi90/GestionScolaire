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

@WebServlet("/ajouter_etudiant")
public class AjouterEtudiantServlet extends HttpServlet {
    
    private UtilisateurDao utilisateurDao = new UtilisateurDao();

    // Affiche le formulaire (quand on clique sur le lien "+ Ajouter un étudiant")
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        Utilisateur admin = (Utilisateur) session.getAttribute("utilisateurActif");
        
        if (admin == null || !"ADMIN".equals(admin.getRole())) {
            response.sendRedirect(request.getContextPath() + "/index.jsp");
            return;
        }

        request.getRequestDispatcher("/WEB-INF/views/ajouter_etudiant.jsp").forward(request, response);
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
        
        // On crée l'objet utilisateur en forçant le rôle "ETUDIANT"
        Utilisateur nouvelEtudiant = new Utilisateur();
        nouvelEtudiant.setNom(nom);
        nouvelEtudiant.setEmail(email);
        nouvelEtudiant.setMotDePasse(password);
        nouvelEtudiant.setRole("ETUDIANT");
        
        // Insertion en base de données
        utilisateurDao.ajouterUtilisateur(nouvelEtudiant);
        
        // Redirection vers le tableau de bord Administrateur
        response.sendRedirect(request.getContextPath() + "/admin");
    }
}