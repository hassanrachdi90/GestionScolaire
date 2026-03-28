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

@WebServlet("/admin_professeurs")
public class AdminProfesseursServlet extends HttpServlet {
    
    private UtilisateurDao utilisateurDao = new UtilisateurDao();

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        Utilisateur admin = (Utilisateur) session.getAttribute("utilisateurActif");
        
        // Sécurité : Seul l'Administrateur a le droit d'être ici
        if (admin == null || !"ADMIN".equals(admin.getRole())) {
            response.sendRedirect(request.getContextPath() + "/index.jsp");
            return;
        }

        // On récupère les profs et on les envoie à la vue
        List<Utilisateur> listeProfs = utilisateurDao.getTousLesProfesseurs();
        request.setAttribute("professeurs", listeProfs);
        
        request.getRequestDispatcher("/WEB-INF/views/admin_professeurs.jsp").forward(request, response);
    }
}
