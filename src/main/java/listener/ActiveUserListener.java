package listener;

import jakarta.servlet.annotation.WebListener;
import jakarta.servlet.http.HttpSessionEvent;
import jakarta.servlet.http.HttpSessionListener;
import java.util.concurrent.atomic.AtomicInteger;

// L'annotation @WebListener permet à Tomcat de détecter ce fichier automatiquement au démarrage
@WebListener
public class ActiveUserListener implements HttpSessionListener {

    // AtomicInteger garantit que le comptage est sûr, même avec des requêtes simultanées
    private static final AtomicInteger activeUsers = new AtomicInteger(0);

    @Override
    public void sessionCreated(HttpSessionEvent se) {
        // Un utilisateur arrive sur le site (création de session)
        activeUsers.incrementAndGet();
        
        // On sauvegarde ce nombre dans le contexte global de l'application (accessible partout)
        se.getSession().getServletContext().setAttribute("nombreUtilisateursActifs", activeUsers.get());
    }

    @Override
    public void sessionDestroyed(HttpSessionEvent se) {
        // Un utilisateur se déconnecte ou sa session expire
        activeUsers.decrementAndGet();
        se.getSession().getServletContext().setAttribute("nombreUtilisateursActifs", activeUsers.get());
    }
}