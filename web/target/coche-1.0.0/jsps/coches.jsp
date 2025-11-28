<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Listado de Coches</title>
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-QWTKZyjpPEjISv5WaRU9OFeRpok6YctnYmDr5pNlyT2bRjXh0JMhjY6hW+ALEwIH" crossorigin="anonymous">
</head>
<body>
<div class="container-fluid">
    <h1 class="mb-5">Coches</h1>
    <div class="mb-3 text-end">
        <c:set var="uriInsertCoche" value="${mvc.uri('formInsertCoche')}"/>
        <a class="btn btn-outline-success" href="${uriInsertCoche}">Nuevo coche</a>
    </div>
    <table class="table table-striped table-hover caption-top">
        <caption>Listado</caption>
        <thead>
        <tr>
            <th class="col-1">Marca</th>
            <th class="col-6">Modelo</th>
            <th class="col-5">Operaciones</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="coche" items="${coches}">
            <c:set var="uriCoche" value="${mvc.uri('getCocheById', {'idCoche': coche.id()})}"/>
            <c:set var="uriUpdateCoche" value="${mvc.uri('formUpdateCocheById', {'idCoche': coche.id()})}"/>
            <c:set var="uriDeleteCoche" value="${mvc.uri('formDeleteCocheById', {'idCoche': coche.id()})}"/>
            <tr>
                <td class="col-1"><a href="${uriCoche}">${coche.marca()}</a></td>
                <td class="col-6 align-middle"><a href="${uriCoche}">${coche.modelo()}</a></td>
                <td class="col-5 align-middle">
                    <a class="btn btn-outline-primary" href="${uriUpdateCoche}">Actualizar</a>
                    &nbsp;&nbsp;&nbsp;
                    <a class="btn btn-outline-danger" href="${uriDeleteCoche}">Eliminar</a>
                </td>
            </tr>
        </c:forEach>
        </tbody>
    </table>
</div>

<script src="https://cdn.jsdelivr.net/npm/@popperjs/core@2.11.8/dist/umd/popper.min.js" integrity="sha384-I7E8VVD/ismYTF4hNIPjVp/Zjvgyol6VFvRkX/vR+Vc4jQkC+hVqc2pM8ODewa9r" crossorigin="anonymous"></script>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.min.js" integrity="sha384-0pUGZvbkm6XF6gxjEnlmuGrJXVbNuzT9qBBavbLwCsOGabYfZo0T0to5eqruptLy" crossorigin="anonymous"></script>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js" integrity="sha384-YvpcrYf0tY3lHB60NNkmXc5s9fDVZLESaAA55NDzOxhy9GkcIdslK1eN7N6jIeHz" crossorigin="anonymous"></script>
</body>
</html>
