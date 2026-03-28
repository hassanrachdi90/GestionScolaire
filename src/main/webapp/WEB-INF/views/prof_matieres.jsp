<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="model.Matiere" %>
<%@ page import="model.Utilisateur" %>
<%
    Utilisateur prof = (Utilisateur) session.getAttribute("utilisateurActif");
    if (prof == null || !"PROFESSEUR".equals(prof.getRole())) {
        response.sendRedirect(request.getContextPath() + "/index.jsp");
        return;
    }
    
    List<Matiere> listeMatieres = (List<Matiere>) request.getAttribute("matieres");
%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Mes Matières - Espace Professeur</title>
    <style>
        /* Reprise du style principal du professeur */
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
        table { width: 100%; max-width: 800px; border-collapse: collapse; margin-top: 20px; background-color: white; box-shadow: 0 2px 5px rgba(0,0,0,0.05); }
        th, td { border: 1px solid #e0e0e0; padding: 12px; text-align: left; }
        th { background-color: #f8f9fa; color: #333; font-weight: 600; border-bottom: 2px solid #004d98; }
        tr:hover { background-color: #f1f5f9; }
        .matiere-icon { font-size: 1.2em; margin-right: 10px; }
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
            <a href="${pageContext.request.contextPath}/professeur">👥 Mes Étudiants</a>
            <a href="${pageContext.request.contextPath}/professeur/matieres" class="active">📚 Mes Matières</a>
        </div>

        <div class="main-content">
            <h3>Les matières que j'enseigne</h3>
            <p style="color: #666; margin-bottom: 20px;">Voici la liste des modules qui vous ont été assignés par l'administration.</p>

            <table>
                <thead>
                    <tr>
                        <th style="width: 15%;">ID</th>
                        <th>Intitulé de la matière</th>
                    </tr>
                </thead>
                <tbody>
                    <% 
                        if (listeMatieres != null && !listeMatieres.isEmpty()) {
                            for (Matiere matiere : listeMatieres) {
                    %>
                                <tr>
                                    <td>#<%= matiere.getIdMatiere() %></td>
                                    <td><span class="matiere-icon">📘</span> <strong><%= matiere.getNomMatiere() %></strong></td>
                                </tr>
                    <%      }
                        } else {
                    %>
                            <tr>
                                <td colspan="2" style="text-align: center; padding: 30px; color: #7f8c8d;">
                                    <em>Aucune matière ne vous est assignée pour le moment. Veuillez contacter l'administrateur.</em>
                                </td>
                            </tr>
                    <%  } %>
                </tbody>
            </table>
        </div>
    </div>

</body>
</html>