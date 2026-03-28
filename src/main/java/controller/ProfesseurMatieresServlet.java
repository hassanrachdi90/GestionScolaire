package controller;


import dao.MatiereDao;
import model.Matiere;
import model.Utilisateur;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

@WebServlet("/professeur/matieres")
public class ProfesseurMatieresServlet extends HttpServlet {
    
    // On réutilise le DAO que nous avons créé précédemment
    private MatiereDao matiereDao = new MatiereDao();

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        Utilisateur prof = (Utilisateur) session.getAttribute("utilisateurActif");
        
        // Sécurité : Vérifier que l'utilisateur est bien un professeur
        if (prof == null || !"PROFESSEUR".equals(prof.getRole())) {
            response.sendRedirect(request.getContextPath() + "/index.jsp");
            return;
        }

        // Récupération des matières spécifiques à ce professeur
        List<Matiere> sesMatieres = matiereDao.getMatieresParProfesseur(prof.getId());
        request.setAttribute("matieres", sesMatieres);

        // Redirection vers la nouvelle page JSP
        request.getRequestDispatcher("/WEB-INF/views/prof_matieres.jsp").forward(request, response);
    }
}