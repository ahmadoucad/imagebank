<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Error page</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/style.css">
</head>
<body class="error-page">
    <h1>An error occurred</h1>

    <%-- Message d'erreur transmis par la commande --%>
    <p class="error-message">Impossible to get images by category: ${error}</p>

    <a href="${pageContext.request.contextPath}/">Go back home</a>
</body>
</html>
