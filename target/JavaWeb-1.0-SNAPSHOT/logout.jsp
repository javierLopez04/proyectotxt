<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Cerrando sesion</title>
</head>
<body>
<%
    session.invalidate();

    response.sendRedirect("login.jsp");
%>
</body>
</html>
