<%--
  Created by IntelliJ IDEA.
  User: administrador
  Date: 2/7/24
  Time: 12:48
  To change this template use File | Settings | File Templates.
--%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<c:choose>
    <c:when test="${action eq 'SELECT'}">
        <c:set var="readonly" value="readonly"/>
    </c:when>
    <c:when test="${action eq 'INSERT'}">
        <c:set var="readonly" value=""/>
        <c:set var="labelSubmit" value="Añadir"/>
        <c:set var="uriForm" value="${mvc.uri('insertCoche')}"/>
        <c:set var="methodForm" value="POST"/>
    </c:when>
    <c:when test="${action eq 'UPDATE'}">
        <c:set var="readonly" value=""/>
        <c:set var="labelSubmit" value="Modificar"/>
        <c:set var="uriForm" value="${mvc.uri('updateCocheById', {'idCoche': coche.id()})}"/>
        <c:set var="methodForm" value="PUT"/>
    </c:when>
    <c:otherwise>
        <c:set var="readonly" value="readonly"/>
        <c:set var="labelSubmit" value="Borrar"/>
        <c:set var="uriForm" value="${mvc.uri('deleteCocheById', {'idCoche': coche.id()})}"/>
        <c:set var="methodForm" value="DELETE"/>
    </c:otherwise>
</c:choose>

<html>
<head>

    <title>Formulario</title>
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-QWTKZyjpPEjISv5WaRU9OFeRpok6YctnYmDr5pNlyT2bRjXh0JMhjY6hW+ALEwIH" crossorigin="anonymous">
</head>
<body>
<div class="container container-fluid">
    <h1 class="mb-5 mt-5">Coche</h1>
    <div class="row">
        <div class="col-9">
            <form method="POST" action="${uriForm}" enctype="application/x-www-form-urlencoded">
                <input name="id" type="hidden" value="${coche.id()}" />
                <input type="hidden" name="_method" value="${methodForm}" />

                <div class="form-group mb-3">
                    <label class="form-label" for="marca">Marca: </label>
                    <input class="form-control" id="marca" name="marca" type="text" minlength="1" maxlength="100" value="${coche.marca()}" placeholder="Marca del coche" aria-errormessage="errorMarca" ${readonly} />
                    <div class="form-text" id="errorMarca"></div>
                </div>

                <div class="form-group mb-3">
                    <label class="form-label" for="modelo">Modelo: </label>
                    <input class="form-control" id="modelo" name="modelo" type="text" minlength="1" maxlength="100" value="${coche.modelo()}" placeholder="Modelo del coche" aria-errormessage="errorModelo" ${readonly} />
                    <div class="form-text" id="errorModelo"></div>
                </div>

                <div class="form-group mb-3">
                    <label class="form-label" for="ano">Año: </label>
                    <input class="form-control" id="ano" name="ano" type="number" min="1886" max="2099" value="${coche.ano()}" placeholder="Año de fabricación" aria-errormessage="errorAno" ${readonly} />
                    <div class="form-text" id="errorAno"></div>
                </div>

                <div class="form-group mb-3">
                    <label class="form-label" for="precio">Precio: </label>
                    <input class="form-control" id="precio" name="precio" type="number" min="0" step="0.01" value="${coche.precio()}" placeholder="Precio" aria-errormessage="errorPrecio" ${readonly} />
                    <div class="form-text" id="errorPrecio"></div>
                </div>

                <div class="form-group mb-3">
                    <label class="form-label" for="descripcion">Descripción: </label>
                    <textarea class="form-control" id="descripcion" name="descripcion" rows="3" ${readonly}>${coche.descripcion()}</textarea>
                    <div class="form-text" id="errorDescripcion"></div>
                </div>

                <c:if test="${action != 'SELECT'}">
                    <input class="form-control" type="submit" value="${labelSubmit}" />
                </c:if>
            </form>
        </div>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/@popperjs/core@2.11.8/dist/umd/popper.min.js" integrity="sha384-I7E8VVD/ismYTF4hNIPjVp/Zjvgyol6VFvRkX/vR+Vc4jQkC+hVqc2pM8ODewa9r" crossorigin="anonymous"></script>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.min.js" integrity="sha384-0pUGZvbkm6XF6gxjEnlmuGrJXVbNuzT9qBBavbLwCsOGabYfZo0T0to5eqruptLy" crossorigin="anonymous"></script>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js" integrity="sha384-YvpcrYf0tY3lHB60NNkmXc5s9fDVZLESaAA55NDzOxhy9GkcIdslK1eN7N6jIeHz" crossorigin="anonymous"></script>
</body>
</html>