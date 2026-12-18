<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Gallery</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/style.css">
</head>
<body>
    <%@ include file="header.jspf" %>

    <h1>Gallerie</h1>

    <%-- Une image par élément de l'attribut "images" transmis par la commande --%>
    <div class="gallery">
        <c:forEach var="image" items="${images}">
            <img src="${pageContext.request.contextPath}/${image.path}" alt="${image.name}" title="${image.name}">
        </c:forEach>
    </div>
</body>
</html>
