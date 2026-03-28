package controller;

import dao.MatiereDao;
import model.Utilisateur;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/supprimer_matiere")
public class SupprimerMatiereServlet extends HttpServlet {
    
    private MatiereDao matiereDao = new MatiereDao();

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        Utilisateur admin = (Utilisateur) session.getAttribute("utilisateurActif");
        
        // Sécurité : Vérifier que c'est bien l'administrateur
        if (admin == null || !"ADMIN".equals(admin.getRole())) {
            response.sendRedirect(request.getContextPath() + "/index.jsp");
            return;
        }

        // On récupère l'ID envoyé dans l'URL (?id=6)
        String idParam = request.getParameter("id");
        
        if (idParam != null && !idParam.isEmpty()) {
            try {
                int idMatiere = Integer.parseInt(idParam);
                
                // Appel de la méthode de suppression transactionnelle
                matiereDao.supprimerMatiere(idMatiere);
                
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }
        }
        
        // Redirection vers la liste des matières mise à jour
        response.sendRedirect(request.getContextPath() + "/admin_matieres");
    }
}