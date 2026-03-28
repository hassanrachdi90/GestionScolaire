<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="model.Note" %>
<%@ page import="model.Utilisateur" %>
<%@ page import="dao.NoteDao" %>
<%
    Utilisateur etudiant = (Utilisateur) session.getAttribute("utilisateurActif");
    if (etudiant == null || !"ETUDIANT".equals(etudiant.getRole())) {
        response.sendRedirect(request.getContextPath() + "/index.jsp");
        return;
    }
    
    NoteDao noteDao = new NoteDao();
    List<Note> bulletin = noteDao.getNotesParEtudiant(etudiant.getId());
    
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
    <title>Mon Bulletin</title>
    <style>
        body { font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; margin: 0; padding: 0; background-color: #f4f4f9; }
        .header { background-color: #27ae60; color: white; padding: 15px 20px; display: flex; justify-content: space-between; align-items: center; }
        .logout-btn { background-color: #c0392b; color: white; padding: 8px 15px; text-decoration: none; border-radius: 4px; font-weight: bold; }
        .container { display: flex; min-height: calc(100vh - 60px); }
        .sidebar { width: 220px; background-color: #2c3e50; padding-top: 20px; }
        .sidebar a { display: block; color: white; padding: 15px; text-decoration: none; border-bottom: 1px solid #1a252f; }
        .sidebar a.active { background-color: #1a252f; border-left: 4px solid #27ae60; }
        .main-content { flex: 1; padding: 30px; }
        
        .bulletin-card { background: white; padding: 25px; border-radius: 8px; box-shadow: 0 4px 6px rgba(0,0,0,0.1); }
        table { width: 100%; border-collapse: collapse; margin-top: 20px; }
        th, td { border-bottom: 1px solid #ddd; padding: 15px; text-align: left; }
        th { background-color: #f8f9fa; color: #333; }
        .grade { font-weight: bold; color: #2980b9; font-size: 1.1em; }
        
        .moyenne-container { margin-top: 30px; padding: 20px; background-color: #e8f8f5; border-left: 5px solid #27ae60; font-size: 1.2em; border-radius: 4px; }
    </style>
</head>
<body>

    <div class="header">
        <h2>Gestion Scolaire - Espace Étudiant</h2>
        <div>
            <span>Étudiant : <%= etudiant.getNom() %></span>
            <a href="${pageContext.request.contextPath}/logout" class="logout-btn">Se déconnecter</a>
        </div>
    </div>

    <div class="container">
        <div class="sidebar">
            <a href="${pageContext.request.contextPath}/etudiant" class="active">📊 Mon Bulletin</a>
        </div>

        <div class="main-content">
            <div class="bulletin-card">
                <h3>Bulletin de Notes - Année en cours</h3>
                
                <table>
                    <thead>
                        <tr>
                            <th>Matière</th>
                            <th>Note (/20)</th>
                            <th>Appréciation du professeur</th>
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
                                        <td><em><%= note.getAppreciation() != null ? note.getAppreciation() : "Pas d'appréciation" %></em></td>
                                    </tr>
                        <%      }
                            } else {
                        %>
                                <tr>
                                    <td colspan="3" style="text-align: center; color: #7f8c8d;">Aucune note n'a encore été saisie pour vous.</td>
                                </tr>
                        <%  } %>
                    </tbody>
                </table>

                <% if (bulletin != null && !bulletin.isEmpty()) { %>
                    <div class="moyenne-container">
                        <strong>Moyenne Générale : </strong> <%= String.format("%.2f", moyenne) %> / 20
                    </div>
                <% } %>
            </div>
        </div>
    </div>

</body>
</html>