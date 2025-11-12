<%@page import="modelo.Medicamento"%>
<%@include file="lib/header.jsp" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%
    Medicamento medicamento = (Medicamento) request.getAttribute("medicamento");
%>

<div class="container mt-4">
    <h2>Editar Medicamento</h2>
    <form action="medicamentos" method="post">
        <input type="hidden" name="action" value="actualizar">

        <div class="mb-3">
            <label class="form-label">Codigo</label>
            <input type="text" name="codigo" class="form-control" value="<%= medicamento.getCodigo()%>" readonly>
        </div>

        <div class="mb-3">
            <label class="form-label">Nombre</label>
            <input type="text" name="nombre" class="form-control" value="<%= medicamento.getNombre()%>" required>
        </div>

        <div class="mb-3">
            <label class="form-label">Tipo Cliente</label>
            <input type="text" name="tipo" class="form-control" value="<%= medicamento.getTipo()%>" required>
        </div>

        <div class="mb-3">
            <label class="form-label">Cantidad</label>
            <input type="number" name="cantidad" class="form-control" value="<%= medicamento.getCantidad()%>" required>
        </div>

        <div class="mb-3">
            <label class="form-label">Fecha de Vencimiento</label>
            <input type="date" name="fechaVencimiento" class="form-control" value="<%= medicamento.getFechaVencimiento()%>" required>
        </div>

        <div class="mb-3">
            <label class="form-label">Precio</label>
            <input type="number" name="precio" step="0.01" class="form-control" value="<%= medicamento.getPrecio()%>" required>
        </div>

        <button type="submit" class="btn btn-primary">Actualizar</button>
        <a href="listar.jsp" class="btn btn-secondary">Cancelar</a>
    </form>
</div>

<%@include file="lib/footer.jsp" %> 