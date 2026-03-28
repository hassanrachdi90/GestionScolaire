package controller;


import dao.MatiereDao;
import dao.UtilisateurDao;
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

@WebServlet("/assigner_matieres")
public class AssignerMatieresServlet extends HttpServlet {
    
    private UtilisateurDao utilisateurDao = new UtilisateurDao();
    private MatiereDao matiereDao = new MatiereDao();

    // Affiche le formulaire avec les cases à cocher
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        Utilisateur admin = (Utilisateur) session.getAttribute("utilisateurActif");
        
        if (admin == null || !"ADMIN".equals(admin.getRole())) {
            response.sendRedirect(request.getContextPath() + "/index.jsp");
            return;
        }

        String idParam = request.getParameter("idProf");
        
        if (idParam != null && !idParam.isEmpty()) {
            try {
                int idProf = Integer.parseInt(idParam);
                
                // On récupère les infos du prof
                Utilisateur prof = utilisateurDao.getUtilisateurParId(idProf);
                
                // On récupère TOUTES les matières existantes dans l'école
                List<Matiere> toutesLesMatieres = matiereDao.getToutesLesMatieres();
                
                // On récupère les matières DÉJÀ assignées à ce prof (pour pré-cocher les cases)
                List<Matiere> matieresDuProf = matiereDao.getMatieresParProfesseur(idProf);
                
                request.setAttribute("professeur", prof);
                request.setAttribute("toutesLesMatieres", toutesLesMatieres);
                request.setAttribute("matieresDuProf", matieresDuProf);
                
                request.getRequestDispatcher("/WEB-INF/views/assigner_matieres.jsp").forward(request, response);
                return;
                
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }
        }
        response.sendRedirect(request.getContextPath() + "/admin_professeurs");
    }

    // Sauvegarde les nouvelles assignations
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        Utilisateur admin = (Utilisateur) session.getAttribute("utilisateurActif");
        
        if (admin == null || !"ADMIN".equals(admin.getRole())) {
            response.sendRedirect(request.getContextPath() + "/index.jsp");
            return;
        }

        try {
            int idProf = Integer.parseInt(request.getParameter("idProf"));
            
            // Récupère toutes les cases qui ont été cochées (les ID des matières)
            String[] idMatieresCochees = request.getParameterValues("matieres");
            
            // Mise à jour en base de données
            matiereDao.mettreAJourMatieresProfesseur(idProf, idMatieresCochees);
            
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }
        
        response.sendRedirect(request.getContextPath() + "/admin_professeurs");
    }
}