<%@page import="java.util.List"%>
<%@page import="modelo.Usuario"%>
<%@include file="lib/header.jsp" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<div class="container mt-4">
    <h2 class="text-center mb-4">Lista de Usuarios</h2>

    <a href="addUsers.jsp" class="btn btn-success mb-3">Agregar Usuario</a>

    <table class="table table-bordered table-hover">
        <thead class="table-dark">
            <tr>
                <th>ID</th><th>Nombre</th><th>Edad</th><th>Correo</th><th>Tipo</th><th>Direccion</th><th>Acciones</th>
            </tr>
        </thead>
        <tbody>
            <%
                List<Usuario> lista = (List<Usuario>) request.getAttribute("usuarios");
                if (lista != null && !lista.isEmpty()) {
                    for (Usuario u : lista) {
            %>
            <tr>
                <td><%=u.getId()%></td>
                <td><%=u.getNombre()%></td>
                <td><%=u.getEdad()%></td>
                <td><%=u.getCorreo()%></td>
                <td><%=u.getTipo()%></td>
                <td><%=u.getDireccion()%></td>
                <td>
                    <form action="ServletUsuarios" method="post" style="display:inline;">
                        <input type="hidden" name="accion" value="editar">
                        <input type="hidden" name="id" value="<%=u.getId()%>">
                        <button class="btn btn-warning btn-sm">Editar</button>
                    </form>
                    <form action="ServletUsuarios" method="post" style="display:inline;">
                        <input type="hidden" name="accion" value="eliminar">
                        <input type="hidden" name="id" value="<%=u.getId()%>">
                        <button class="btn btn-danger btn-sm">Eliminar</button>
                    </form>
                </td>
            </tr>
            <% }} else { %>
            <tr><td colspan="7" class="text-center">No hay usuarios registrados.</td></tr>
            <% } %>
        </tbody>
    </table>
</div>

<%@include file="lib/footer.jsp" %>