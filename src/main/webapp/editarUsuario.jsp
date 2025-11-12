<%@page import="modelo.Usuario"%>
<%@include file="lib/header.jsp" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%
    Usuario usuario = (Usuario) request.getAttribute("usuario");
    if (usuario == null) {
%>
    <div class="container mt-4 text-center">
        <h3 class="text-danger"> No se encontro el usuario a editar.</h3>
        <a href="ServletUsuarios?accion=listar" class="btn btn-secondary mt-3">Volver</a>
    </div>
<%
    } else {
%>

<div class="container mt-4">
    <h2>Editar Usuario</h2>
    <form action="ServletUsuarios" method="post">
        <input type="hidden" name="accion" value="actualizar">

        <div class="mb-3">
            <label>ID</label>
            <input class="form-control" name="id" value="<%= usuario.getId() %>" readonly>
        </div>
        <div class="mb-3">
            <label>Nombre</label>
            <input class="form-control" name="nombre" value="<%= usuario.getNombre() %>" required>
        </div>
        <div class="mb-3">
            <label>Edad</label>
            <input type="number" class="form-control" name="edad" value="<%= usuario.getEdad() %>" required>
        </div>
        <div class="mb-3">
            <label>Correo</label>
            <input type="email" class="form-control" name="correo" value="<%= usuario.getCorreo() %>" required>
        </div>
        <div class="mb-3">
            <label>Tipo Usuario</label>
            <select class="form-control" name="tipo">
                <option <%= "Administrador".equals(usuario.getTipo()) ? "selected" : "" %>>Administrador</option>
                <option <%= "Empleado".equals(usuario.getTipo()) ? "selected" : "" %>>Empleado</option>
                <option <%= "Cliente".equals(usuario.getTipo()) ? "selected" : "" %>>Cliente</option>
            </select>
        </div>
        <div class="mb-3">
            <label>Direccion</label>
            <input class="form-control" name="direccion" value="<%= usuario.getDireccion() %>" required>
        </div>
        <div class="mb-3">
            <label>Contraseña</label>
            <input type="password" class="form-control" name="contrasena" value="<%= usuario.getContrasena() %>" required>
        </div>

        <button type="submit" class="btn btn-primary">Actualizar</button>
        <a href="ServletUsuarios?accion=listar" class="btn btn-secondary">Cancelar</a>
    </form>
</div>

<% } %>

<%@include file="lib/footer.jsp" %>
