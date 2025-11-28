<%--
  Created by IntelliJ IDEA.
  User: administrador
  Date: 2/7/24
  Time: 19:05
  To change this template use File | Settings | File Templates.
--%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<c:choose>
    <c:when test="${action eq 'SELECT'}">
        <c:set var="readonly" value="readonly"/>
    </c:when>
    <c:when test="${action eq 'INSERT'}">
        <c:set var="readonly" value=""/>
        <c:set var="labelSubmit" value="Añadir"/>
        <c:set var="uriForm" value="${mvc.uri('insertMarca')}"/>
        <c:set var="methodForm" value="POST"/>
    </c:when>
    <c:when test="${action eq 'UPDATE'}">
        <c:set var="readonly" value=""/>
        <c:set var="labelSubmit" value="Modificar"/>
        <c:set var="uriForm" value="${mvc.uri('updateMarcaById', {'idMarca': marca.id()})}"/>
        <c:set var="methodForm" value="PUT"/>
    </c:when>
    <c:otherwise>
        <c:set var="readonly" value="readonly"/>
        <c:set var="labelSubmit" value="Borrar"/>
        <c:set var="uriForm" value="${mvc.uri('deleteMarcaById', {'idMarca': marca.id()})}"/>
        <c:set var="methodForm" value="DELETE"/>
    </c:otherwise>
</c:choose>

<html>
<head>
    <title>Marca</title>
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-QWTKZyjpPEjISv5WaRU9OFeRpok6YctnYmDr5pNlyT2bRjXh0JMhjY6hW+ALEwIH" crossorigin="anonymous">
</head>
<body>
<div class="container container-fluid">
    <h1 class="mb-5 mt-5">Marca</h1>
    <div class="row">
        <div class="col-9">
            <form method="POST" action="${uriForm}" enctype="application/x-www-form-urlencoded">
                <input name="id" type="hidden" value="${marca.id()}" />
                <input type="hidden" name="_method" value="${methodForm}" />

                <div class="form-group mb-3">
                    <label class="form-label"   for="nombre">Nombre: </label>
                    <input class="form-control" id="nombre"  name="nombre"  type="text"  minlength="1" maxlength="100" value="${marca.nombre()}" placeholder="Nombre de la marca" aria-errormessage="errorNombre"  ${readonly} />
                    <div   class="form-text"    id="errorNombre"> </div>
                </div>


                <div class="form-group mb-3">
                    <label class="form-label" for="pais_origen">País: </label>
                    <input class="form-control" id="pais_origen" name="pais_origen" type="text" maxlength="200" value="${marca.pais_origen()}" placeholder="País de origen" aria-errormessage="errorPais_origen" ${readonly}/>
                    <div class="form-text" id="errorPais_origen"></div>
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