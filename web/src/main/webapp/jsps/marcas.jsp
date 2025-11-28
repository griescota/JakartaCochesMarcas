<%--
  Created by IntelliJ IDEA.
  User: administrador
  Date: 2/7/24
  Time: 19:09
  To change this template use File | Settings | File Templates.
--%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setBundle basename="Strings" var="Strings"/>
<html>
<head>
    <title><fmt:message key="tittle.marca" bundle="${Strings}"/></title>
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-QWTKZyjpPEjISv5WaRU9OFeRpok6YctnYmDr5pNlyT2bRjXh0JMhjY6hW+ALEwIH" crossorigin="anonymous">
</head>
<body>
<div class="container-fluid">
    <h1 class="mb-5">Marca</h1>
    <div class="float-end">
        <c:set var="uriInsertMarca" value="${mvc.uri('formInsertMarca')}"/>
        <a class="btn btn-outline-success" href="${uriInsertMarca}"><fmt:message key="label.nuevaMarca" bundle="${Strings}"/> </a><br/>

    </div>
    <table class="table table-striped table-hover caption-top">
        <caption><fmt:message key="table.caption" bundle="${Strings}"/></caption>
        <thead>
        <tr>
            <th class="col-1"><fmt:message key="table.header.marca" bundle="${Strings}"/></th>
            <th class="col-6"><fmt:message key="table.header.modelo" bundle="${Strings}"/></th>
            <th class="col-5"><fmt:message key="table.header.operaciones" bundle="${Strings}"/></th>
        </tr>
        </thead>
        <tbody class="table-group-divider">
        <c:forEach var="marca" items="${marcas}">
            <c:set var="uriMarca" value="${mvc.uri('getMarcaById', {'idMarca': marca.id()})}"/>
            <c:set var="uriUpdateMarca" value="${mvc.uri('formUpdateMarcaById', {'idMarca': marca.id()})}"/>
            <c:set var="uriDeleteMarca" value="${mvc.uri('formDeleteMarcaById', {'idMarca': marca.id()})}"/>


            <tr>
                <td class="col-1">  <a href="${uriMarca}">${marca.nombre()}</a> </td>
                <td class="col-6 align-middle"> <a href="${uriMarca}">${marca.pais_origen()}</a> </td>
                <td class="col-5 align-middle">
                    <a class="btn btn-outline-primary" href="${uriUpdateMarca}"><fmt:message key="button.actualizar" bundle="${Strings}"/></a>
                    &nbsp;&nbsp;&nbsp;
                    <a class="btn btn-outline-danger" href="${uriDeleteMarca}"><fmt:message key="button.eliminar" bundle="${Strings}"/></a>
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
