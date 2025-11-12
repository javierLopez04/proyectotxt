<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="lib/header.jsp" %> 

<!DOCTYPE html>
<html>
    <head>
        <title>Registrar Usuario</title>
    </head>
    <body>

        <div class="container mt-5"> 
            <h2 class="text-center mb-4">Registro de Usuario</h2> 

            <form method="post" action="ServletUsuarios" enctype="multipart/form-data" class="mx-auto" style="max-width: 600px;"> 

                <input type="hidden" name="accion" value="registrar">

                <div class="form-group mb-3">
                    <label>Identificacion</label>
                    <input type="text" class="form-control" name="id" placeholder="Identificacion" required>
                </div>

                <div class="form-group mb-3">
                    <label>Nombre</label>
                    <input type="text" class="form-control" name="nombre" placeholder="Nombre" required>
                </div>

                <div class="form-group mb-3">
                    <label>Edad</label>
                    <input type="number" class="form-control" name="edad" placeholder="Edad" required>
                </div>

                <div class="form-group mb-3">
                    <label>Correo</label>
                    <input type="email" class="form-control" name="correo" placeholder="Correo" required>
                </div>

                <div class="form-group mb-3">
                    <label>Tipo de Usuario</label>
                    <select class="form-control" name="tipo" required>
                        <option value="Administrador">Administrador</option>
                        <option value="Empleado">Empleado</option>
                        <option value="Cliente">Cliente</option>
                    </select>
                </div>

                <div class="form-group mb-3">
                    <label>Direccion</label>
                    <input type="text" class="form-control" name="direccion" placeholder="Direccion" required>
                </div>

                <div class="form-group mb-3">
                    <label for="password">Contraseña</label>
                    <input type="password" class="form-control" name="contrasena" required>
                </div>

                <div class="form-group mb-4">
                    <label for="imagenPerfil">Imagen de Perfil</label>
                    <input type="file" class="form-control" name="imagenPerfil">
                </div>

                <div class="d-flex justify-content-between">
                    <button type="submit" class="btn btn-primary">Registrar</button>
                    <a href="login.jsp" class="btn btn-secondary">Volver al Login</a>
                </div>
            </form>

            <br>

            <h3 class="text-center mt-4">Mensaje</h3>
            <div class="alert alert-secondary text-center" role="alert">
                <%
                    String identificacion = request.getParameter("id");
                    String nombre = request.getParameter("nombre");
                    String tipoUsuario = request.getParameter("tipo");

                    if (nombre != null && tipoUsuario != null) {
                        String saludo = "Su nombre es " + nombre + " y su rol es " + tipoUsuario;
                        out.print(saludo);
                    } else {
                        out.print("Complete el formulario y presione Registrar");
                    }
                %>
            </div>
        </div>

        <%@include file="lib/footer.jsp" %> 
    </body>
</html>
