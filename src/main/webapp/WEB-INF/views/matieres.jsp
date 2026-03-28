<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="model.Matiere" %>
<%@ page import="model.Utilisateur" %>
<%
    // Vérification de sécurité : Seul l'admin peut voir cette page
    Utilisateur admin = (Utilisateur) session.getAttribute("utilisateurActif");
    if (admin == null || !"ADMIN".equals(admin.getRole())) {
        response.sendRedirect(request.getContextPath() + "/index.jsp");
        return;
    }
    
    // Récupération de la liste des matières envoyée par MatiereServlet
    List<Matiere> listeMatieres = (List<Matiere>) request.getAttribute("matieres");
%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Gestion des Matières</title>
    <style>
        body { font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; margin: 0; padding: 0; background-color: #f4f4f9; }
        .header { background-color: #2c3e50; color: white; padding: 15px 20px; display: flex; justify-content: space-between; align-items: center; }
        .logout-btn { background-color: #e74c3c; color: white; padding: 8px 15px; text-decoration: none; border-radius: 4px; font-weight: bold; }
        .logout-btn:hover { background-color: #c0392b; }
        .container { display: flex; min-height: calc(100vh - 60px); }
        .sidebar { width: 220px; background-color: #34495e; padding-top: 20px; }
        .sidebar a { display: block; color: white; padding: 15px; text-decoration: none; border-bottom: 1px solid #2c3e50; }
        .sidebar a:hover, .sidebar a.active { background-color: #2c3e50; border-left: 4px solid #3498db; }
        .main-content { flex: 1; padding: 30px; }
        
        .add-form { background: white; padding: 20px; border-radius: 8px; box-shadow: 0 2px 5px rgba(0,0,0,0.05); margin-bottom: 25px; display: flex; gap: 15px; align-items: center; }
        .add-form input[type="text"] { flex: 1; padding: 10px; border: 1px solid #ccc; border-radius: 4px; font-size: 15px; }
        .add-btn { background-color: #2ecc71; color: white; padding: 10px 20px; border: none; border-radius: 4px; cursor: pointer; font-weight: bold; font-size: 15px; }
        .add-btn:hover { background-color: #27ae60; }
        
        table { width: 100%; border-collapse: collapse; background-color: white; box-shadow: 0 2px 5px rgba(0,0,0,0.05); border-radius: 8px; overflow: hidden; }
        th, td { border-bottom: 1px solid #eee; padding: 15px; text-align: left; }
        th { background-color: #3498db; color: white; font-weight: 600; }
        tr:hover { background-color: #f9f9f9; }
        
        .btn-delete { background-color: #e74c3c; color: white; padding: 6px 12px; text-decoration: none; border-radius: 4px; font-size: 13px; }
        .btn-delete:hover { background-color: #c0392b; }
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
            <a href="${pageContext.request.contextPath}/admin_professeurs">👨‍🏫 Gérer les Professeurs</a>
            <a href="${pageContext.request.contextPath}/matieres" class="active">📚 Gérer les Matières</a>
        </div>

        <div class="main-content">
            <h3 style="color: #2c3e50; margin-top: 0;">Modules d'enseignement</h3>
            
            <form class="add-form" action="${pageContext.request.contextPath}/admin_matieres" method="post">
                <input type="text" name="nomMatiere" placeholder="Nom de la nouvelle matière (ex: Architecture Web)" required>
                <button type="submit" class="add-btn">+ Créer la matière</button>
            </form>

            <table>
                <thead>
                    <tr>
                        <th style="width: 10%;">ID</th>
                        <th style="width: 70%;">Intitulé de la matière</th>
                        <th style="width: 20%;">Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <% 
                        if (listeMatieres != null && !listeMatieres.isEmpty()) {
                            for (Matiere matiere : listeMatieres) {
                    %>
                                <tr>
                                    <td>#<%= matiere.getIdMatiere() %></td>
                                    <td><strong><%= matiere.getNomMatiere() %></strong></td>
                                    <td>
                                        <a href="${pageContext.request.contextPath}/supprimer_matiere?id=<%= matiere.getIdMatiere() %>" 
                                           class="btn-delete" 
                                           onclick="return confirm('Êtes-vous sûr de vouloir supprimer cette matière ?');">
                                           Supprimer
                                        </a>
                                    </td>
                                </tr>
                    <%      }
                        } else {
                    %>
                            <tr>
                                <td colspan="3" style="text-align: center; padding: 30px; color: #7f8c8d;">
                                    Aucune matière n'est actuellement enregistrée dans la base de données.
                                </td>
                            </tr>
                    <%  } %>
                </tbody>
            </table>
        </div>
    </div>

</body>
</html>