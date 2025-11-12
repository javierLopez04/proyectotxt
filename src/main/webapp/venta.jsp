<%@include file="lib/header.jsp" %>
<%@page import="modelo.Usuario"%>
<%@page import="modelo.Medicamento"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<div class="container mt-4">
    <h2 class="text-center mb-4">Registrar Venta</h2>

    <form action="VentaServlet" method="post">
        <input type="hidden" name="accion" value="registrar">

        <div class="mb-3">
            <label class="form-label">Seleccione Usuario</label>
            <select class="form-select" name="idUsuario" required>
                <option value="">Seleccione</option>
                <%
                    List<Usuario> usuarios = (List<Usuario>) request.getAttribute("usuarios");
                    if (usuarios != null) {
                        for (Usuario u : usuarios) {
                %>
                <option value="<%=u.getId()%>"><%=u.getNombre()%> - <%=u.getCorreo()%></option>
                <% 
                        }
                    } 
                %>
            </select>
        </div>

        <div class="mb-3">
            <label class="form-label">Seleccione Medicamento</label>
            <select class="form-select" name="codigoMedicamento" required>
                <option value="">Seleccione</option>
                <%
                    List<Medicamento> medicamentos = (List<Medicamento>) request.getAttribute("medicamentos");
                    if (medicamentos != null) {
                        for (Medicamento m : medicamentos) {
                %>
                <option value="<%=m.getCodigo()%>"><%=m.getNombre()%> - $<%=m.getPrecio()%></option>
                <% 
                        }
                    } 
                %>
            </select>
        </div>

        <div class="mb-3">
            <label class="form-label">Cantidad</label>
            <input type="number" name="cantidad" class="form-control" required min="1">
        </div>

        <button type="submit" class="btn btn-primary">Generar Reporte</button>

        <%
            String mensaje = (String) request.getAttribute("mensaje");
            if (mensaje != null) {
        %>
            <div class="alert alert-info text-center mt-3"><%= mensaje %></div>
        <%
            }
        %>
    </form>
</div>

<%@include file="lib/footer.jsp" %>