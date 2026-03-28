<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="model.Note" %>
<%@ page import="model.Utilisateur" %>
<%
    Utilisateur prof = (Utilisateur) session.getAttribute("utilisateurActif");
    if (prof == null || !"PROFESSEUR".equals(prof.getRole())) {
        response.sendRedirect(request.getContextPath() + "/index.jsp");
        return;
    }
    
    List<Note> bulletin = (List<Note>) request.getAttribute("notes");
    Utilisateur etudiant = (Utilisateur) request.getAttribute("etudiantConsulte");
    
    // Calcul de la moyenne générale
    double somme = 0;
    double moyenne = 0;
    if (bulletin != null && !bulletin.isEmpty()) {
        for (Note n : bulletin) {
            somme += n.getValeur();
        }
        moyenne = somme / bulletin.size();
    }
%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Dossier Étudiant</title>
    <style>
        body { font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; margin: 0; padding: 0; background-color: #f4f4f9; }
        .header { background-color: #004d98; color: white; padding: 15px 20px; display: flex; justify-content: space-between; align-items: center; }
        .main-content { padding: 30px; max-width: 900px; margin: 0 auto; }
        
        .bulletin-card { background: white; padding: 25px; border-radius: 8px; box-shadow: 0 4px 6px rgba(0,0,0,0.1); }
        .top-actions { margin-bottom: 20px; }
        .btn-retour { background-color: #7f8c8d; color: white; padding: 8px 15px; text-decoration: none; border-radius: 4px; font-weight: bold; }
        .btn-retour:hover { background-color: #95a5a6; }
        
        table { width: 100%; border-collapse: collapse; margin-top: 20px; }
        th, td { border-bottom: 1px solid #ddd; padding: 15px; text-align: left; }
        th { background-color: #f8f9fa; color: #333; }
        .grade { font-weight: bold; color: #2980b9; font-size: 1.1em; }
        
        .moyenne-container { margin-top: 30px; padding: 20px; background-color: #e8f8f5; border-left: 5px solid #27ae60; font-size: 1.2em; border-radius: 4px; }
    </style>
</head>
<body>

    <div class="header">
        <h2>Gestion Scolaire - Panel Professeur</h2>
        <div>
            <span>Professeur : <%= prof.getNom() %></span>
        </div>
    </div>

    <div class="main-content">
        <div class="top-actions">
            <a href="${pageContext.request.contextPath}/professeur" class="btn-retour">← Retour à la liste des étudiants</a>
        </div>

        <div class="bulletin-card">
            <% if (etudiant != null) { %>
                <h3 style="color: #004d98; margin-top: 0;">Dossier de l'étudiant : <%= etudiant.getNom() %></h3>
                <p><strong>Email :</strong> <%= etudiant.getEmail() %></p>
            <% } else { %>
                <h3>Dossier Étudiant</h3>
            <% } %>
            
            <table>
                <thead>
                    <tr>
                        <th>Matière</th>
                        <th>Note (/20)</th>
                        <th>Appréciation</th>
                    </tr>
                </thead>
                <tbody>
                    <% 
                        if (bulletin != null && !bulletin.isEmpty()) {
                            for (Note note : bulletin) {
                    %>
                                <tr>
                                    <td><strong><%= note.getNomMatiere() %></strong></td>
                                    <td class="grade"><%= String.format("%.2f", note.getValeur()) %></td>
                                    <td><em><%= note.getAppreciation() != null ? note.getAppreciation() : "-" %></em></td>
                                </tr>
                    <%      }
                        } else {
                    %>
                            <tr>
                                <td colspan="3" style="text-align: center; color: #7f8c8d;">Cet étudiant n'a encore reçu aucune note.</td>
                            </tr>
                    <%  } %>
                </tbody>
            </table>

            <% if (bulletin != null && !bulletin.isEmpty()) { %>
                <div class="moyenne-container">
                    <strong>Moyenne Actuelle : </strong> <%= String.format("%.2f", moyenne) %> / 20
                </div>
            <% } %>
        </div>
    </div>

</body>
</html>