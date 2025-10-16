<%@include file="lib/header.jsp" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<div>
    <img src="images/icons8-farmacia-tienda-48.png" alt="banner principal" style="width:10%; height:auto;">
</div>

<div class="container mt-4 text-center">

    <form action="registroUsuario.jsp" method="GET">
        <button type="submit" class="btn btn-primary btn-lg">Registrar Usuario</button>
    </form>

    <form action="medicamentos.jsp" method="GET">
        <button type="submit" class="btn btn-primary btn-lg">Registrar Medicamento</button>
    </form>

    <form action="medicamentos" method="POST" class="mt-3">
        <input type="hidden" name="action" value="listar">
        <button type="submit" class="btn btn-success btn-lg">Ver Inventario</button>
    </form>
</div>

<%@include file="lib/footer.jsp" %>