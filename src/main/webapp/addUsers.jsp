<%@include file="lib/header.jsp" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<div class="container mt-4">
    <h2>Registrar Usuario</h2>
    <form action="ServletUsuarios" method="post">
        <input type="hidden" name="accion" value="registrar">

        <div class="mb-3"><label>ID</label><input class="form-control" name="id" required></div>
        <div class="mb-3"><label>Nombre</label><input class="form-control" name="nombre" required></div>
        <div class="mb-3"><label>Edad</label><input type="number" class="form-control" name="edad" required></div>
        <div class="mb-3"><label>Correo</label><input type="email" class="form-control" name="correo" required></div>
        <div class="mb-3"><label>Tipo Usuario</label>
            <select class="form-control" name="tipo">
                <option>Administrador</option>
                <option>Empleado</option>
                <option>Cliente</option>
            </select>
        </div>
        <div class="mb-3"><label>Direccion</label><input class="form-control" name="direccion" required></div>
        <div class="mb-3"><label>Contraseña</label><input type="password" class="form-control" name="contrasena" required></div>

        <button type="submit" class="btn btn-primary">Guardar</button>
        <a href="ServletUsuarios?accion=listar" class="btn btn-secondary">Ver Usuarios</a>
    </form>
</div>

<%@include file="lib/footer.jsp" %>
