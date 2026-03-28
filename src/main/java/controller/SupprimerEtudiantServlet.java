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

@WebServlet("/supprimer_etudiant")
public class SupprimerEtudiantServlet extends HttpServlet {
    
    private UtilisateurDao utilisateurDao = new UtilisateurDao();

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        Utilisateur admin = (Utilisateur) session.getAttribute("utilisateurActif");
        
        // Sécurité maximale : seul un ADMIN connecté peut déclencher cette action
        if (admin == null || !"ADMIN".equals(admin.getRole())) {
            response.sendRedirect(request.getContextPath() + "/index.jsp");
            return;
        }

        // Récupération de l'ID passé dans l'URL (ex: supprimer_etudiant?id=6)
        String idParam = request.getParameter("id");
        
        if (idParam != null && !idParam.isEmpty()) {
            try {
                int id = Integer.parseInt(idParam);
                
                // On s'assure que l'administrateur ne peut pas se supprimer lui-même par erreur !
                if (id != admin.getId()) {
                    utilisateurDao.supprimerUtilisateur(id);
                }
                
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }
        }
        
        // Une fois supprimé (ou en cas d'erreur d'URL), on redirige vers la liste des étudiants
        response.sendRedirect(request.getContextPath() + "/admin");
    }
}
