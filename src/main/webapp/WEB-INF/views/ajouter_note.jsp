<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="model.Matiere" %>
<%
    List<Matiere> matieres = (List<Matiere>) request.getAttribute("matieres");
    String idEtudiant = (String) request.getAttribute("idEtudiant");
%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Ajouter une note</title>
    <style>
        body { font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; background-color: #f4f4f9; display: flex; justify-content: center; align-items: center; height: 100vh; margin: 0; }
        .form-container { background: white; padding: 30px; border-radius: 8px; box-shadow: 0 4px 15px rgba(0,0,0,0.1); width: 100%; max-width: 500px; }
        h3 { color: #004d98; margin-top: 0; }
        .form-group { margin-bottom: 20px; }
        label { display: block; margin-bottom: 8px; font-weight: 500; color: #333; }
        select, input[type="number"], textarea { width: 100%; padding: 10px; border: 1px solid #ccc; border-radius: 4px; box-sizing: border-box; font-family: inherit; }
        .btn-submit { background-color: #2ecc71; color: white; border: none; padding: 12px 20px; border-radius: 4px; cursor: pointer; font-weight: bold; width: 100%; font-size: 16px; }
        .btn-submit:hover { background-color: #27ae60; }
        .btn-cancel { display: block; text-align: center; margin-top: 15px; color: #7f8c8d; text-decoration: none; }
        .btn-cancel:hover { color: #c0392b; }
    </style>
</head>
<body>

    <div class="form-container">
        <h3>Saisir une nouvelle note</h3>
        
        <form action="${pageContext.request.contextPath}/ajouter_note" method="post">
            <input type="hidden" name="idEtudiant" value="<%= idEtudiant %>">
            
            <div class="form-group">
                <label for="idMatiere">Matière</label>
                <select name="idMatiere" id="idMatiere" required>
                    <option value="">-- Sélectionnez votre matière --</option>
                    <% if (matieres != null) {
                        for (Matiere m : matieres) { %>
                            <option value="<%= m.getIdMatiere() %>"><%= m.getNomMatiere() %></option>
                    <%  }
                    } %>
                </select>
            </div>
            
            <div class="form-group">
                <label for="valeur">Note (sur 20)</label>
                <input type="number" name="valeur" id="valeur" step="0.25" min="0" max="20" required placeholder="Ex: 15.5">
            </div>
            
            <div class="form-group">
                <label for="appreciation">Appréciation (Optionnelle)</label>
                <textarea name="appreciation" id="appreciation" rows="3" placeholder="Commentaire sur le travail de l'étudiant..."></textarea>
            </div>
            
            <button type="submit" class="btn-submit">Enregistrer la note</button>
            <a href="${pageContext.request.contextPath}/professeur" class="btn-cancel">Annuler et retourner au tableau de bord</a>
        </form>
    </div>

</body>
</html>