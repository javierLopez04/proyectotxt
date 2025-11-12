<%@page import="modelo.Usuario"%>
<%@include file="lib/header.jsp" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%
    response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
    response.setHeader("Pragma", "no-cache");
    response.setDateHeader("Expires", 0);

    Usuario usuarioSesion = (Usuario) session.getAttribute("usuario");
    if (usuarioSesion == null) {
        response.sendRedirect("ServletUsuarios");
        return;
    }
%>

<div class="container text-center mt-4">
    <img src="images/icons8-farmacia-tienda-48.png" alt="banner principal" style="width:10%; height:auto;">
    <h3 class="mt-3">Bienvenido, <%= usuarioSesion.getNombre() %> 👋</h3>
</div>

<div class="container mt-4 text-center">

    <form action="addUsers.jsp" method="GET">
        <button type="submit" class="btn btn-primary btn-lg">Registrar Usuario</button>
    </form>

    <form action="medicamentos.jsp" method="GET">
        <button type="submit" class="btn btn-primary btn-lg">Registrar Medicamento</button>
    </form>

    <form action="medicamentos" method="POST" class="mt-3">
        <input type="hidden" name="action" value="listar">
        <button type="submit" class="btn btn-success btn-lg">Ver Inventario</button>
    </form>

    <form action="VentaServlet" method="get" class="mt-3">
        <button type="submit" class="btn btn-warning btn-lg">Registrar Venta / Reporte</button>
    </form>

    <form action="logout.jsp" method="post" class="mt-3">
        <button type="submit" class="btn btn-danger btn-lg">Cerrar Sesion</button>
    </form>
</div>

<%@include file="lib/footer.jsp" %>