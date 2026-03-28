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
import java.util.ArrayList;
import java.util.List;

@WebServlet("/admin")
public class AdminServlet extends HttpServlet {
    private UtilisateurDao utilisateurDao = new UtilisateurDao();

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        Utilisateur user = (Utilisateur) session.getAttribute("utilisateurActif");
        
        // Sécurité : Vérifier si l'utilisateur est connecté et est un ADMIN
        if (user == null || !"ADMIN".equals(user.getRole())) {
            response.sendRedirect("index.jsp");
            return;
        }
        
        List<Utilisateur> listeEtudiants;
        String search = request.getParameter("search");
        
        if (search != null && !search.trim().isEmpty()) {
            // On utilise la nouvelle méthode en précisant qu'on cherche un ETUDIANT
        	listeEtudiants = utilisateurDao.rechercherUtilisateurs(search.trim(), "ETUDIANT");
        } else {
        	listeEtudiants = utilisateurDao.getTousLesEtudiants();
        }

        // Récupérer la liste des étudiants pour l'afficher dans le tableau de bord
        request.setAttribute("etudiants", listeEtudiants);
                
        // Rediriger vers la vue (JSP)
        request.getRequestDispatcher("/WEB-INF/views/admin_dashboard.jsp").forward(request, response);
    }
}