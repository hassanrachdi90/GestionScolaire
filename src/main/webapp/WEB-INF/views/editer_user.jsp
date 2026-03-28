<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="model.Utilisateur" %>
<%
    Utilisateur admin = (Utilisateur) session.getAttribute("utilisateurActif");
    if (admin == null || !"ADMIN".equals(admin.getRole())) {
        response.sendRedirect(request.getContextPath() + "/index.jsp");
        return;
    }
    
    Utilisateur user = (Utilisateur) request.getAttribute("user");
    
    if (user == null) {
        response.sendRedirect(request.getContextPath() + "/admin");
        return;
    }
%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Modifier</title>
    <style>
        body { font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; background-color: #f4f4f9; display: flex; justify-content: center; align-items: center; height: 100vh; margin: 0; }
        .form-container { background: white; padding: 35px; border-radius: 8px; box-shadow: 0 4px 15px rgba(0,0,0,0.1); width: 100%; max-width: 450px; }
        h3 { color: #f39c12; margin-top: 0; margin-bottom: 25px; text-align: center; }
        .form-group { margin-bottom: 20px; }
        label { display: block; margin-bottom: 8px; font-weight: 500; color: #333; }
        input[type="text"], input[type="email"] { width: 100%; padding: 12px; border: 1px solid #ccc; border-radius: 4px; box-sizing: border-box; font-size: 14px; }
        .btn-submit { background-color: #f39c12; color: white; border: none; padding: 12px 20px; border-radius: 4px; cursor: pointer; font-weight: bold; width: 100%; font-size: 16px; margin-top: 10px; }
        .btn-submit:hover { background-color: #d68910; }
        .btn-cancel { display: block; text-align: center; margin-top: 15px; color: #7f8c8d; text-decoration: none; font-size: 14px; }
        .btn-cancel:hover { color: #c0392b; }
    </style>
</head>
<body>

    <div class="form-container">
        <h3>✏️ Modifier l'ID #<%= user.getId() %></h3>
        
        <form action="${pageContext.request.contextPath}/editer_user" method="post">
            
            <input type="hidden" name="id" value="<%= user.getId() %>">
            
            <div class="form-group">
                <label for="nom">Nom Complet</label>
                <input type="text" name="nom" id="nom" required value="<%= user.getNom() %>">
            </div>
            
            <div class="form-group">
                <label for="email">Adresse Email</label>
                <input type="email" name="email" id="email" required value="<%= user.getEmail() %>">
            </div>
            
            <button type="submit" class="btn-submit">Mettre à jour les informations</button>
            <a href="${pageContext.request.contextPath}/admin" class="btn-cancel">Annuler et retourner à la liste</a>
        </form>
    </div>

</body>
</html>