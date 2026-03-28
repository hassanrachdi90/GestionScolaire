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

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
	
	private UtilisateurDao utilisateurDao = new UtilisateurDao();
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        
        Utilisateur user = utilisateurDao.authentifier(email, password);
        
        // Simulation pour l'exemple :
       // Utilisateur user = new Utilisateur(1, "Admin Test", email, "ETUDIANT"); 
        
        if (user != null) {
            HttpSession session = request.getSession();
            session.setAttribute("utilisateurActif", user);
            
            // Routage selon le rôle
            switch (user.getRole()) {
                case "ADMIN":
                    response.sendRedirect("admin");
                    break;
                case "PROFESSEUR":
                    response.sendRedirect("professeur");
                    break;
                case "ETUDIANT":
                    response.sendRedirect("etudiant");
                    break;
            }
        } else {
            request.setAttribute("erreur", "Identifiants incorrects");
            request.getRequestDispatcher("index.jsp").forward(request, response);
        }
    }
}