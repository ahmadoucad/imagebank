<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Subscription</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/style.css">
</head>
<body>
    <%@ include file="header.jspf" %>

    <%-- Formulaire envoyé à la même URL, avec page=custom --%>
    <form action="${pageContext.request.contextPath}/" method="get">
        <input type="hidden" name="page" value="custom">
        <fieldset>
            <legend>Choisissez une catégorie et le nombre d'images que vous souhaitez</legend>
            <table>
                <tr>
                    <td><label for="number">Nombre d'images</label></td>
                    <td><input type="number" id="number" name="number" value="100"></td>
                </tr>
                <tr>
                    <td><label for="category">Choix de categorie</label></td>
                    <td>
                        <select id="category" name="category">
                            <c:forEach var="category" items="${categories}">
                                <option value="${category.name}">${category.name}</option>
                            </c:forEach>
                        </select>
                    </td>
                </tr>
                <tr>
                    <td></td>
                    <td><input type="submit" value="Valider"></td>
                </tr>
            </table>
        </fieldset>
    </form>
</body>
</html>
