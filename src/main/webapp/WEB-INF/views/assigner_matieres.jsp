<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="model.Matiere" %>
<%@ page import="model.Utilisateur" %>

<%! 
    // On utilise <%! pour déclarer une méthode globale sur la page
    public boolean isAssigned(int idMatiere, List<Matiere> listeProf) {
        if (listeProf != null) {
            for (Matiere m : listeProf) {
                if (m.getIdMatiere() == idMatiere) return true;
            }
        }
        return false;
    }
%>

<%
    Utilisateur admin = (Utilisateur) session.getAttribute("utilisateurActif");
    if (admin == null || !"ADMIN".equals(admin.getRole())) {
        response.sendRedirect(request.getContextPath() + "/index.jsp");
        return;
    }
    
    Utilisateur prof = (Utilisateur) request.getAttribute("professeur");
    List<Matiere> toutesLesMatieres = (List<Matiere>) request.getAttribute("toutesLesMatieres");
    List<Matiere> matieresDuProf = (List<Matiere>) request.getAttribute("matieresDuProf");
    
%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Assigner des Matières</title>
    <style>
        body { font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; background-color: #f4f4f9; display: flex; justify-content: center; align-items: center; min-height: 100vh; margin: 0; }
        .form-container { background: white; padding: 35px; border-radius: 8px; box-shadow: 0 4px 15px rgba(0,0,0,0.1); width: 100%; max-width: 500px; }
        h3 { color: #9b59b6; margin-top: 0; margin-bottom: 25px; text-align: center; }
        .matiere-list { margin-bottom: 25px; max-height: 300px; overflow-y: auto; border: 1px solid #eee; padding: 15px; border-radius: 4px; }
        .checkbox-group { margin-bottom: 12px; display: flex; align-items: center; }
        .checkbox-group input { margin-right: 10px; width: 18px; height: 18px; cursor: pointer; }
        .checkbox-group label { cursor: pointer; color: #333; font-size: 15px; }
        .btn-submit { background-color: #9b59b6; color: white; border: none; padding: 12px 20px; border-radius: 4px; cursor: pointer; font-weight: bold; width: 100%; font-size: 16px; }
        .btn-submit:hover { background-color: #8e44ad; }
        .btn-cancel { display: block; text-align: center; margin-top: 15px; color: #7f8c8d; text-decoration: none; font-size: 14px; }
    </style>
</head>
<body>

    <div class="form-container">
        <h3>📚 Assigner des modules</h3>
        <p style="text-align: center; color: #666; margin-bottom: 20px;">
            Professeur : <strong><%= prof != null ? prof.getNom() : "" %></strong>
        </p>
        
        <form action="${pageContext.request.contextPath}/assigner_matieres" method="post">
            <input type="hidden" name="idProf" value="<%= prof != null ? prof.getId() : "" %>">
            
            <div class="matiere-list">
                <% 
                    if (toutesLesMatieres != null && !toutesLesMatieres.isEmpty()) {
                        for (Matiere m : toutesLesMatieres) {
                            boolean isChecked = isAssigned(m.getIdMatiere(), matieresDuProf);
                %>
                            <div class="checkbox-group">
                                <input type="checkbox" id="mat_<%= m.getIdMatiere() %>" name="matieres" value="<%= m.getIdMatiere() %>" <%= isChecked ? "checked" : "" %>>
                                <label for="mat_<%= m.getIdMatiere() %>"><%= m.getNomMatiere() %></label>
                            </div>
                <%      }
                    } else {
                %>
                        <p style="color: #e74c3c;">Aucune matière n'existe dans la base de données. Créez-en une d'abord.</p>
                <%  } %>
            </div>
            
            <button type="submit" class="btn-submit">Sauvegarder les assignations</button>
            <a href="${pageContext.request.contextPath}/admin_professeurs" class="btn-cancel">Annuler et retourner</a>
        </form>
    </div>

</body>
</html>