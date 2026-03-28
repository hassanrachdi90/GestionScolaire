<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="model.Utilisateur" %>
<%
    // Double vérification de sécurité (au cas où)
    Utilisateur admin = (Utilisateur) session.getAttribute("utilisateurActif");
    if (admin == null || !"ADMIN".equals(admin.getRole())) {
        response.sendRedirect(request.getContextPath() + "/index.jsp");
        return;
    }
    
    // Récupération de la liste envoyée par le Servlet
    List<Utilisateur> listeEtudiants = (List<Utilisateur>) request.getAttribute("etudiants");
%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Espace Administrateur</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 0; padding: 0; background-color: #f4f4f9; }
        .header { background-color: #2c3e50; color: white; padding: 15px 20px; display: flex; justify-content: space-between; align-items: center; }
        .logout-btn { background-color: #e74c3c; color: white; padding: 8px 15px; text-decoration: none; border-radius: 4px; }
        .container { display: flex; min-height: calc(100vh - 60px); }
        .sidebar { width: 200px; background-color: #34495e; padding-top: 20px; }
        .sidebar a { display: block; color: white; padding: 15px; text-decoration: none; border-bottom: 1px solid #2c3e50; }
        .sidebar a:hover { background-color: #2c3e50; }
        .main-content { flex: 1; padding: 20px; }
        table { width: 100%; border-collapse: collapse; margin-top: 20px; background-color: white; }
        th, td { border: 1px solid #ddd; padding: 12px; text-align: left; }
        th { background-color: #3498db; color: white; }
        .action-btn { padding: 5px 10px; text-decoration: none; border-radius: 3px; color: white; margin-right: 5px; }
        .edit { background-color: #f39c12; }
        .delete { background-color: #e74c3c; }
        .add-btn { background-color: #2ecc71; color: white; padding: 10px 15px; text-decoration: none; border-radius: 4px; display: inline-block; }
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
            <a href="logout" class="logout-btn">Se déconnecter</a>
        </div>
    </div>

    <div class="container">
        <div class="sidebar">
            <a href="admin" style="background-color: #2c3e50;">🎓 Gérer les Étudiants</a>
            <a href="admin_professeurs">👨‍🏫 Gérer les Professeurs</a>
            <a href="admin_matieres">📚 Gérer les Matières</a>
        </div>

        <div class="main-content">
            <h3>Liste des Étudiants</h3>
            
			<a href="${pageContext.request.contextPath}/ajouter_etudiant" class="add-btn">+ Ajouter un étudiant</a>
			
			<form action="${pageContext.request.contextPath}/admin" method="get" style="margin-bottom: 20px; display: flex; gap: 10px;">
    
    <input type="text" name="search" value="${param.search}" placeholder="🔍 Rechercher un étudiant par nom ou email..." 
           style="flex: 1; padding: 10px; border: 1px solid #ccc; border-radius: 4px; font-size: 15px;">
    
    <button type="submit" style="background-color: #3498db; color: white; border: none; padding: 10px 20px; border-radius: 4px; cursor: pointer; font-weight: bold;">
        Rechercher
    </button>
    
    <% if (request.getParameter("search") != null && !request.getParameter("search").isEmpty()) { %>
        <a href="${pageContext.request.contextPath}/admin" 
           style="padding: 10px 20px; background-color: #e74c3c; color: white; text-decoration: none; border-radius: 4px; font-weight: bold; display: flex; align-items: center;">
            X Annuler
        </a>
    <% } %>
</form>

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
                        if (listeEtudiants != null && !listeEtudiants.isEmpty()) {
                            for (Utilisateur etudiant : listeEtudiants) {
                    %>
                                <tr>
                                    <td><%= etudiant.getId() %></td>
                                    <td><%= etudiant.getNom() %></td>
                                    <td><%= etudiant.getEmail() %></td>
                                    <td>
                                        <a href="editer_user?id=<%= etudiant.getId() %>" class="action-btn edit">Modifier</a>
                                        <a href="supprimer_etudiant?id=<%= etudiant.getId() %>" class="action-btn delete" onclick="return confirm('Êtes-vous sûr de vouloir supprimer cet étudiant ?');">Supprimer</a>
                                    </td>
                                </tr>
                    <%      }
                        } else {
                    %>
                            <tr>
                                <td colspan="4" style="text-align: center;">Aucun étudiant trouvé dans la base de données.</td>
                            </tr>
                    <%  } %>
                </tbody>
            </table>
        </div>
    </div>

</body>
</html>