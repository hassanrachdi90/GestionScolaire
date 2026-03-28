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

@WebServlet("/editer_user")
public class EditerUserServlet extends HttpServlet {
    
    private UtilisateurDao utilisateurDao = new UtilisateurDao();

    // 1. Affiche le formulaire pré-rempli
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        Utilisateur admin = (Utilisateur) session.getAttribute("utilisateurActif");
        
        if (admin == null || !"ADMIN".equals(admin.getRole())) {
            response.sendRedirect(request.getContextPath() + "/index.jsp");
            return;
        }

        // Récupération de l'ID passé dans l'URL
        String idParam = request.getParameter("id");
        
        if (idParam != null && !idParam.isEmpty()) {
            try {
                int id = Integer.parseInt(idParam);
                Utilisateur user = utilisateurDao.getUtilisateurParId(id);
                
                // On envoie l'étudiant à la JSP
                request.setAttribute("user", user);
                request.getRequestDispatcher("/WEB-INF/views/editer_user.jsp").forward(request, response);
                
            } catch (NumberFormatException e) {
                response.sendRedirect(request.getContextPath() + "/admin");
            }
        } else {
            response.sendRedirect(request.getContextPath() + "/admin");
        }
    }

    // 2. Traite la mise à jour des données
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        Utilisateur admin = (Utilisateur) session.getAttribute("utilisateurActif");
        
        if (admin == null || !"ADMIN".equals(admin.getRole())) {
            response.sendRedirect(request.getContextPath() + "/index.jsp");
            return;
        }

        // Récupération des données du formulaire
        int id = Integer.parseInt(request.getParameter("id"));
        String nom = request.getParameter("nom");
        String email = request.getParameter("email");
        
        // Création de l'objet mis à jour
        Utilisateur usertModifie = new Utilisateur();
        usertModifie.setId(id);
        usertModifie.setNom(nom);
        usertModifie.setEmail(email);
        
        // Mise à jour en base de données
        utilisateurDao.modifierUtilisateur(usertModifie);
        
        // Retour à la liste
        response.sendRedirect(request.getContextPath() + "/admin");
    }
}