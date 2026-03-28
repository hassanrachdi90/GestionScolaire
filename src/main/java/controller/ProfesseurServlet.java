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
import java.util.List;

@WebServlet("/professeur")
public class ProfesseurServlet extends HttpServlet {
    
    private UtilisateurDao utilisateurDao = new UtilisateurDao();

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        Utilisateur user = (Utilisateur) session.getAttribute("utilisateurActif");
        
        if (user == null || !"PROFESSEUR".equals(user.getRole())) {
            response.sendRedirect(request.getContextPath() + "/index.jsp");
            return;
        }

        // 1. On récupère le paramètre de recherche depuis l'URL (?search=...)
        String search = request.getParameter("search");
        List<Utilisateur> mesEtudiants;

        // 2. Si une recherche est lancée, on filtre, sinon on récupère tout
        if (search != null && !search.trim().isEmpty()) {
            mesEtudiants = utilisateurDao.rechercherUtilisateurs(search.trim(), "ETUDIANT");
        } else {
            mesEtudiants = utilisateurDao.getTousLesEtudiants();
        }
        
        request.setAttribute("etudiants", mesEtudiants);
        
        request.getRequestDispatcher("/WEB-INF/views/prof_dashboard.jsp").forward(request, response);
    }
}