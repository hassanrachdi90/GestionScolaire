<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="model.Utilisateur" %>
<%
    // Sécurité : Vérifier que l'utilisateur est bien un professeur
    Utilisateur prof = (Utilisateur) session.getAttribute("utilisateurActif");
    if (prof == null || !"PROFESSEUR".equals(prof.getRole())) {
        response.sendRedirect(request.getContextPath() + "/index.jsp");
        return;
    }
    
    // Récupération de la liste des étudiants assignés à ce professeur (envoyée par ProfesseurServlet)
    List<Utilisateur> listeEtudiants = (List<Utilisateur>) request.getAttribute("etudiants");
%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Espace Professeur</title>
    <style>
        /* Reprise du style principal pour la cohérence */
        body { font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; margin: 0; padding: 0; background-color: #f4f4f9; }
        .header { background-color: #004d98; color: white; padding: 15px 20px; display: flex; justify-content: space-between; align-items: center; }
        .logout-btn { background-color: #a50044; color: white; padding: 8px 15px; text-decoration: none; border-radius: 4px; font-weight: bold; }
        .logout-btn:hover { background-color: #7a0032; }
        .container { display: flex; min-height: calc(100vh - 60px); }
        .sidebar { width: 220px; background-color: #2c3e50; padding-top: 20px; }
        .sidebar a { display: block; color: white; padding: 15px; text-decoration: none; border-bottom: 1px solid #1a252f; }
        .sidebar a:hover, .sidebar a.active { background-color: #1a252f; border-left: 4px solid #004d98; }
        .main-content { flex: 1; padding: 20px; }
        
        /* Style des tableaux */
        table { width: 100%; border-collapse: collapse; margin-top: 20px; background-color: white; box-shadow: 0 2px 5px rgba(0,0,0,0.05); }
        th, td { border: 1px solid #e0e0e0; padding: 12px; text-align: left; }
        th { background-color: #f8f9fa; color: #333; font-weight: 600; }
        tr:hover { background-color: #f1f5f9; }
        
        /* Boutons d'action */
        .action-btn { padding: 6px 12px; text-decoration: none; border-radius: 4px; color: white; font-size: 14px; display: inline-block; }
        .add-grade { background-color: #2ecc71; }
        .add-grade:hover { background-color: #27ae60; }
        .view-grades { background-color: #3498db; }
        .view-grades:hover { background-color: #2980b9; }
    </style>
</head>
<body>

    <div class="header">
        <h2>Gestion Scolaire - Panel Professeur</h2>
        <div>
            <span>Professeur : <%= prof.getNom() %></span>
            <a href="${pageContext.request.contextPath}/logout" class="logout-btn">Se déconnecter</a>
        </div>
    </div>

    <div class="container">
        <div class="sidebar">
            <a href="${pageContext.request.contextPath}/professeur" class="active">👥 Mes Étudiants</a>
            <a href="${pageContext.request.contextPath}/professeur/matieres">📚 Mes Matières</a>
        </div>

        <div class="main-content">
            <h3>Liste de vos étudiants</h3>
            <p style="color: #666; margin-bottom: 20px;">Sélectionnez un étudiant pour consulter son dossier ou ajouter une nouvelle note.</p>
			<form action="${pageContext.request.contextPath}/professeur" method="get" style="margin-bottom: 20px; display: flex; gap: 10px;">
    
    <input type="text" name="search" value="${param.search}" placeholder="🔍 Rechercher un étudiant par nom ou email..." 
           style="flex: 1; padding: 10px; border: 1px solid #ccc; border-radius: 4px; font-size: 15px;">
    
    <button type="submit" style="background-color: #3498db; color: white; border: none; padding: 10px 20px; border-radius: 4px; cursor: pointer; font-weight: bold;">
        Rechercher
    </button>
    
    <% if (request.getParameter("search") != null && !request.getParameter("search").isEmpty()) { %>
        <a href="${pageContext.request.contextPath}/professeur" 
           style="padding: 10px 20px; background-color: #e74c3c; color: white; text-decoration: none; border-radius: 4px; font-weight: bold; display: flex; align-items: center;">
            X Annuler
        </a>
    <% } %>
</form>
            <table>
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Nom de l'étudiant</th>
                        <th>Email</th>
                        <th>Actions rapides</th>
                    </tr>
                </thead>
                <tbody>
                    <% 
                        if (listeEtudiants != null && !listeEtudiants.isEmpty()) {
                            for (Utilisateur etudiant : listeEtudiants) {
                    %>
                                <tr>
                                    <td><%= etudiant.getId() %></td>
                                    <td><strong><%= etudiant.getNom() %></strong></td>
                                    <td><%= etudiant.getEmail() %></td>
                                    <td>
                                        <a href="${pageContext.request.contextPath}/ajouter_note?idEtudiant=<%= etudiant.getId() %>" class="action-btn add-grade">+ Ajouter une note</a>
                                       <a href="${pageContext.request.contextPath}/voir_notes?idEtudiant=<%= etudiant.getId() %>" class="action-btn view-grades">Voir le bulletin</a>
                                    </td>
                                </tr>
                    <%      }
                        } else {
                    %>
                            <tr>
                                <td colspan="4" style="text-align: center; padding: 30px; color: #7f8c8d;">
                                    <em>Aucun étudiant ne vous est assigné pour le moment.</em>
                                </td>
                            </tr>
                    <%  } %>
                </tbody>
            </table>
        </div>
    </div>

</body>
</html>