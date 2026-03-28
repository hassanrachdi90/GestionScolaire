package controller;


import dao.NoteDao;
import dao.UtilisateurDao;
import model.Note;
import model.Utilisateur;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

@WebServlet("/voir_notes")
public class VoirNotesServlet extends HttpServlet {
    
    private NoteDao noteDao = new NoteDao();
    private UtilisateurDao utilisateurDao = new UtilisateurDao();

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        Utilisateur prof = (Utilisateur) session.getAttribute("utilisateurActif");
        
        // Sécurité : Vérifier que c'est bien un professeur
        if (prof == null || !"PROFESSEUR".equals(prof.getRole())) {
            response.sendRedirect(request.getContextPath() + "/index.jsp");
            return;
        }

        // Récupération de l'ID passé dans l'URL (?idEtudiant=...)
        String idParam = request.getParameter("idEtudiant");
        
        if (idParam != null && !idParam.isEmpty()) {
            try {
                int idEtudiant = Integer.parseInt(idParam);
                
                // On récupère les notes ET les infos de l'étudiant
                List<Note> notesEtudiant = noteDao.getNotesParEtudiant(idEtudiant);
                Utilisateur etudiant = utilisateurDao.getUtilisateurParId(idEtudiant);
                
                request.setAttribute("notes", notesEtudiant);
                request.setAttribute("etudiantConsulte", etudiant);
                
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }
        }

        request.getRequestDispatcher("/WEB-INF/views/prof_voir_notes.jsp").forward(request, response);
    }
}
