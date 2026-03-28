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

@WebServlet("/admin_matieres")
public class MatiereServlet extends HttpServlet {
    
    private MatiereDao matiereDao = new MatiereDao();

    // Affiche la liste complète des matières
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        Utilisateur admin = (Utilisateur) session.getAttribute("utilisateurActif");
        
        // Sécurité : Vérifier que c'est bien l'Administrateur
        if (admin == null || !"ADMIN".equals(admin.getRole())) {
            response.sendRedirect(request.getContextPath() + "/index.jsp");
            return;
        }

        // Récupération des données depuis la base Oracle
        List<Matiere> listeMatieres = matiereDao.getToutesLesMatieres();
        request.setAttribute("matieres", listeMatieres);
        
        // Envoi vers la vue
        request.getRequestDispatcher("/WEB-INF/views/matieres.jsp").forward(request, response);
    }

    // Traite l'ajout d'une nouvelle matière
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        Utilisateur admin = (Utilisateur) session.getAttribute("utilisateurActif");
        
        // Sécurité
        if (admin == null || !"ADMIN".equals(admin.getRole())) {
            response.sendRedirect(request.getContextPath() + "/index.jsp");
            return;
        }

        // Récupère le nom saisi dans le formulaire JSP
        String nomMatiere = request.getParameter("nomMatiere");
        
        // Vérification anti-vide avant d'insérer
        if (nomMatiere != null && !nomMatiere.trim().isEmpty()) {
            matiereDao.ajouterMatiere(nomMatiere);
        }
        
        // Recharge la page (redirige vers le doGet) pour afficher la liste mise à jour
        response.sendRedirect(request.getContextPath() + "/admin_matieres");
    }
    
    
}