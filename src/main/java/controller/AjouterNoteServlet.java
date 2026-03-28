package controller;


import dao.MatiereDao;
import dao.NoteDao;
import model.Matiere;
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

@WebServlet("/ajouter_note")
public class AjouterNoteServlet extends HttpServlet {
    
    private MatiereDao matiereDao = new MatiereDao();
    private NoteDao noteDao = new NoteDao();

    // Affiche le formulaire
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        Utilisateur prof = (Utilisateur) session.getAttribute("utilisateurActif");
        
        if (prof == null || !"PROFESSEUR".equals(prof.getRole())) {
            response.sendRedirect(request.getContextPath() + "/index.jsp");
            return;
        }

        // On récupère l'ID de l'étudiant passé dans l'URL (?idEtudiant=X)
        String idEtudiant = request.getParameter("idEtudiant");
        
        // On récupère les matières du professeur pour remplir le menu déroulant
        List<Matiere> sesMatieres = matiereDao.getMatieresParProfesseur(prof.getId());
        
        request.setAttribute("matieres", sesMatieres);
        request.setAttribute("idEtudiant", idEtudiant);
        
        request.getRequestDispatcher("/WEB-INF/views/ajouter_note.jsp").forward(request, response);
    }

    // Traite la soumission du formulaire
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        Utilisateur prof = (Utilisateur) session.getAttribute("utilisateurActif");
        
        if (prof == null || !"PROFESSEUR".equals(prof.getRole())) {
            response.sendRedirect(request.getContextPath() + "/index.jsp");
            return;
        }

        try {
            // Récupération des données du formulaire
            int idEtudiant = Integer.parseInt(request.getParameter("idEtudiant"));
            int idMatiere = Integer.parseInt(request.getParameter("idMatiere"));
            double valeur = Double.parseDouble(request.getParameter("valeur"));
            String appreciation = request.getParameter("appreciation");

            // Création de l'objet Note et sauvegarde
            Note nouvelleNote = new Note(0, idEtudiant, idMatiere, valeur, appreciation);
            noteDao.ajouterNote(nouvelleNote);

            // Redirection vers le tableau de bord avec un message de succès (optionnel)
            response.sendRedirect(request.getContextPath() + "/professeur");
            
        } catch (NumberFormatException e) {
            // Gérer l'erreur si l'utilisateur entre du texte au lieu d'un nombre pour la note
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/professeur");
        }
    }
}