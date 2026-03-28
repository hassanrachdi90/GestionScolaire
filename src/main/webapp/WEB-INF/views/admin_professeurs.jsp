<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="model.Utilisateur" %>
<%
    Utilisateur admin = (Utilisateur) session.getAttribute("utilisateurActif");
    if (admin == null || !"ADMIN".equals(admin.getRole())) {
        response.sendRedirect(request.getContextPath() + "/index.jsp");
        return;
    }
    
    List<Utilisateur> listeProfs = (List<Utilisateur>) request.getAttribute("professeurs");
%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Gestion des Professeurs</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 0; padding: 0; background-color: #f4f4f9; }
        .header { background-color: #2c3e50; color: white; padding: 15px 20px; display: flex; justify-content: space-between; align-items: center; }
        .logout-btn { background-color: #e74c3c; color: white; padding: 8px 15px; text-decoration: none; border-radius: 4px; }
        .container { display: flex; min-height: calc(100vh - 60px); }
        .sidebar { width: 200px; background-color: #34495e; padding-top: 20px; }
        .sidebar a { display: block; color: white; padding: 15px; text-decoration: none; border-bottom: 1px solid #2c3e50; }
        .sidebar a:hover, .sidebar a.active { background-color: #2c3e50; border-left: 4px solid #3498db; }
        .main-content { flex: 1; padding: 20px; }
        
        table { width: 100%; border-collapse: collapse; margin-top: 20px; background-color: white; box-shadow: 0 2px 4px rgba(0,0,0,0.1); }
        th, td { border: 1px solid #ddd; padding: 12px; text-align: left; }
        th { background-color: #3498db; color: white; }
        .action-btn { padding: 5px 10px; text-decoration: none; border-radius: 3px; color: white; margin-right: 5px; font-size: 13px; }
        .edit { background-color: #f39c12; }
        .delete { background-color: #e74c3c; }
        .assign { background-color: #9b59b6; }
        .add-btn { background-color: #2ecc71; color: white; padding: 10px 15px; text-decoration: none; border-radius: 4px; display: inline-block; font-weight: bold; }
    </style>
</head>
<body>

    <div class="header">
        <h2>Gestion Scolaire - Panel Administrateur</h2>
        <div>
        <span style="background-color: #27ae60; color: white; padding: 5px 10px; border-radius: 20px; font-size: 14px; font-weight: bold;">
                🟢 ${applicationScope.nombreUtilisateursActifs != null ? applicationScope.nombreUtilisateursActifs : 1} en ligne
            </span>
            <span>Bienvenue, <%= admin.getNom() %></span>
            <a href="${pageContext.request.contextPath}/logout" class="logout-btn">Se déconnecter</a>
        </div>
    </div>

    <div class="container">
        <div class="sidebar">
            <a href="${pageContext.request.contextPath}/admin">🎓 Gérer les Étudiants</a>
            <a href="${pageContext.request.contextPath}/admin_professeurs" class="active">👨‍🏫 Gérer les Professeurs</a>
            <a href="${pageContext.request.contextPath}/admin_matieres">📚 Gérer les Matières</a>
        </div>

        <div class="main-content">
            <h3>Équipe Pédagogique (Professeurs)</h3>
            
            <a href="${pageContext.request.contextPath}/ajouter_professeur" class="add-btn">+ Ajouter un professeur</a>

            <table>
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Nom Complet</th>
                        <th>Email</th>
                        <th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <% 
                        if (listeProfs != null && !listeProfs.isEmpty()) {
                            for (Utilisateur prof : listeProfs) {
                    %>
                                <tr>
                                    <td><%= prof.getId() %></td>
                                    <td><strong><%= prof.getNom() %></strong></td>
                                    <td><%= prof.getEmail() %></td>
                                    <td>
                                        <a href="${pageContext.request.contextPath}/assigner_matieres?idProf=<%= prof.getId() %>" class="action-btn assign">Assigner Matières</a>
                                        <a href="${pageContext.request.contextPath}/editer_user?id=<%= prof.getId() %>" class="action-btn edit">Modifier</a>
                                        <a href="${pageContext.request.contextPath}/supprimer_etudiant?id=<%= prof.getId() %>" class="action-btn delete" onclick="return confirm('Supprimer ce professeur ?');">Supprimer</a>
                                    </td>
                                </tr>
                    <%      }
                        } else {
                    %>
                            <tr>
                                <td colspan="4" style="text-align: center;">Aucun professeur trouvé.</td>
                            </tr>
                    <%  } %>
                </tbody>
            </table>
        </div>
    </div>

</body>
</html>