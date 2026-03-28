package filter;


import model.Utilisateur;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.logging.FileHandler;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

// On intercepte TOUTES les requêtes du site ("/*")
@WebFilter("/*")
public class ActionLogFilter implements Filter {

    private Logger logger = Logger.getLogger("ActionLogger");
    private FileHandler fileHandler;

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        try {
            // Création du fichier log dans le dossier "logs" de votre serveur Tomcat
            String logPath = System.getProperty("catalina.base") + "/logs/gestion_ecole_actions.log";
            System.out.println(logPath);
            // Le "true" permet d'ajouter à la fin du fichier sans écraser l'historique précédent
            fileHandler = new FileHandler(logPath, true);
            fileHandler.setFormatter(new SimpleFormatter());
            logger.addHandler(fileHandler);
            
            // On désactive l'affichage dans la console pour ne pas la polluer
            logger.setUseParentHandlers(false); 
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) 
            throws IOException, ServletException {
        
        HttpServletRequest req = (HttpServletRequest) request;
        String urlDemande = req.getRequestURI();

        // Petite astuce : on ignore les fichiers statiques pour ne pas spammer le fichier log
        if (!urlDemande.endsWith(".css") && !urlDemande.endsWith(".js") && !urlDemande.endsWith(".png")) {
            
            HttpSession session = req.getSession(false);
            String identiteUser = "Anonyme";
            
            // Vérifier si un utilisateur est connecté
            if (session != null && session.getAttribute("utilisateurActif") != null) {
                Utilisateur u = (Utilisateur) session.getAttribute("utilisateurActif");
                identiteUser = u.getEmail() + " (" + u.getRole() + ")";
            }

            String action = req.getMethod(); // GET ou POST
            String dateHeure = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

            // Construction du message de log
            String messageLog = String.format("Date: %s | Utilisateur: %s | Action: %s | URL: %s", 
                                              dateHeure, identiteUser, action, urlDemande);
            
            // Écriture dans le fichier
            logger.info(messageLog);
        }

        // IMPORTANT : Laisser la requête continuer son chemin vers le Servlet ou la JSP !
        chain.doFilter(request, response);
    }

    @Override
    public void destroy() {
        if (fileHandler != null) {
            fileHandler.close();
        }
    }
}