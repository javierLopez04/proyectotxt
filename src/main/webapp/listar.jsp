<%@page import="modelo.Medicamento"%>
<%@page import="java.util.LinkedList"%>
<%@include file="lib/header.jsp" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<div class="container mt-4">
    <h2 class="text-center mb-4">Inventario de Medicamentos</h2>

    <form class="mb-3" method="post" action="medicamentos">
        <input type="hidden" name="action" value="buscar">
        <div class="input-group">
            <input type="text" name="codigo" class="form-control" placeholder="Buscar por codigo">
            <button class="btn btn-primary" type="submit">Buscar</button>
        </div>
    </form>

    <form action="medicamentos" method="post" style="display:inline;">
        <input type="hidden" name="action" value="eliminarVencidos">
        <button class="btn btn-danger mb-3">Eliminar Vencidos</button>
    </form>

    <a href="medicamentos.jsp" class="btn btn-success mb-3">Añadir Medicamento</a>

    <table class="table table-bordered table-hover">
        <thead class="table-dark">
            <tr>
                <th>Codigo</th><th>Nombre</th><th>Tipo</th><th>Cantidad</th>
                <th>Vencimiento</th><th>Precio</th><th>Acciones</th>
            </tr>
        </thead>
        <tbody>
            <%
                LinkedList<Medicamento> lista = (LinkedList<Medicamento>) request.getAttribute("medicamentos");
                if (lista != null && !lista.isEmpty()) {
                    for (Medicamento m : lista) {
            %>
            <tr>
                <td><%=m.getCodigo()%></td>
                <td><%=m.getNombre()%></td>
                <td><%=m.getTipo()%></td>
                <td><%=m.getCantidad()%></td>
                <td><%=m.getFechaVencimiento()%></td>
                <td><%=m.getPrecio()%></td>
                <td>

                    <form action="medicamentos" method="post" style="display:inline;">
                        <input type="hidden" name="action" value="editar">
                        <input type="hidden" name="codigo" value="<%=m.getCodigo()%>">
                        <button class="btn btn-warning btn-sm">Editar</button>
                    </form>

                    <form action="medicamentos" method="post" style="display:inline;">
                        <input type="hidden" name="action" value="eliminar">
                        <input type="hidden" name="codigo" value="<%=m.getCodigo()%>">
                        <button class="btn btn-danger btn-sm">Eliminar</button>
                    </form>
                </td>
            </tr>
            <%
                }
            } else {
            %>
            <tr><td colspan="7" class="text-center">No hay medicamentos registrados.</td></tr>
            <% }%>
        </tbody>
    </table>
</div>

<%@include file="lib/footer.jsp" %>