<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="model.Utilisateur" %>
<%
    Utilisateur admin = (Utilisateur) session.getAttribute("utilisateurActif");
    if (admin == null || !"ADMIN".equals(admin.getRole())) {
        response.sendRedirect(request.getContextPath() + "/index.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Ajouter un Professeur</title>
    <style>
        body { font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; background-color: #f4f4f9; display: flex; justify-content: center; align-items: center; height: 100vh; margin: 0; }
        .form-container { background: white; padding: 35px; border-radius: 8px; box-shadow: 0 4px 15px rgba(0,0,0,0.1); width: 100%; max-width: 450px; }
        h3 { color: #8e44ad; margin-top: 0; margin-bottom: 25px; text-align: center; } /* Couleur violette pour différencier */
        .form-group { margin-bottom: 20px; }
        label { display: block; margin-bottom: 8px; font-weight: 500; color: #333; }
        input[type="text"], input[type="email"], input[type="password"] { width: 100%; padding: 12px; border: 1px solid #ccc; border-radius: 4px; box-sizing: border-box; font-size: 14px; }
        .btn-submit { background-color: #9b59b6; color: white; border: none; padding: 12px 20px; border-radius: 4px; cursor: pointer; font-weight: bold; width: 100%; font-size: 16px; margin-top: 10px; }
        .btn-submit:hover { background-color: #8e44ad; }
        .btn-cancel { display: block; text-align: center; margin-top: 15px; color: #7f8c8d; text-decoration: none; font-size: 14px; }
        .btn-cancel:hover { color: #c0392b; }
    </style>
</head>
<body>

    <div class="form-container">
        <h3>👨‍🏫 Inscrire un nouveau professeur</h3>
        
        <form action="${pageContext.request.contextPath}/ajouter_professeur" method="post">
            
            <div class="form-group">
                <label for="nom">Nom Complet</label>
                <input type="text" name="nom" id="nom" required placeholder="Ex: Prof. Alan Turing">
            </div>
            
            <div class="form-group">
                <label for="email">Adresse Email</label>
                <input type="email" name="email" id="email" required placeholder="alan.turing@ecole.com">
            </div>
            
            <div class="form-group">
                <label for="password">Mot de passe provisoire</label>
                <input type="password" name="password" id="password" required placeholder="••••••••">
            </div>
            
            <button type="submit" class="btn-submit">Enregistrer le professeur</button>
            <a href="${pageContext.request.contextPath}/admin_professeurs" class="btn-cancel">Annuler et retourner à la liste</a>
        </form>
    </div>

</body>
</html>