<%@include file="lib/header.jsp" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<div class="container mt-4">
    <h2>Registrar Medicamento</h2>
    <form action="medicamentos" method="post">
        <input type="hidden" name="action" value="registrar">
        <div class="mb-3"><label>Codigo</label><input class="form-control" name="codigo" required></div>
        <div class="mb-3"><label>Nombre</label><input class="form-control" name="nombre" required></div>
        <div class="mb-3"><label>Tipo Cliente (Clinica, Hospital, Farmacia)</label><input class="form-control" name="tipo" required></div>
        <div class="mb-3"><label>Cantidad</label><input type="number" class="form-control" name="cantidad" required></div>
        <div class="mb-3"><label>Fecha de Vencimiento</label><input type="date" class="form-control" name="fechaVencimiento" required></div>
        <div class="mb-3"><label>Precio</label><input type="number" step="0.01" class="form-control" name="precio" required></div>
        <button type="submit" class="btn btn-primary">Registrar</button>
        <a href="listar.jsp" class="btn btn-secondary">Ver Inventario</a>
    </form>
</div>

<%@include file="lib/footer.jsp" %>