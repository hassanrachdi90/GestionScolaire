package controller;


import model.Utilisateur;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

import dao.UtilisateurDao;

@WebServlet("/etudiant")
public class EtudiantServlet extends HttpServlet {
	
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        Utilisateur user = (Utilisateur) session.getAttribute("utilisateurActif");
        
        if (user == null || !"ETUDIANT".equals(user.getRole())) {
            response.sendRedirect("index.jsp");
            return;
        }
        
        // Ici, vous ajouterez la logique pour récupérer les notes de cet étudiant avec NoteDao
        request.getRequestDispatcher("/WEB-INF/views/etudiant_bulletin.jsp").forward(request, response);
    }
}
