package controller;


import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/logout")
public class LogoutServlet extends HttpServlet {
    
    // On utilise doGet car l'utilisateur clique sur un simple lien <a>
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // 1. Récupérer la session actuelle sans en créer une nouvelle (false)
        HttpSession session = request.getSession(false);
        
        // 2. Si une session existe, on la détruit
        if (session != null) {
            session.invalidate(); // C'est cette méthode qui efface "utilisateurActif"
        }
        
        // 3. Rediriger l'utilisateur vers la page de connexion
        response.sendRedirect(request.getContextPath() + "/index.jsp");
    }
}