**Germán Riesco Tamames**

## Descripción del Proyecto
El proyecto consiste en la creación de un módulo denominado **web**, que explota los recursos proporcionados por el módulo **gateway**.  
Este módulo se ha desarrollado utilizando **Jakarta MVC** y proporciona una interfaz web para gestionar entidades como **Coches** y **Marcas**.  

El módulo web ofrece funcionalidades completas de **CRUD** para estas entidades y se comunica con el módulo gateway mediante un DAO que realiza peticiones RESTful.

---

## Estructura de Paquetes

### `es.upsa.dasi.web.adapters.input.controllers`
Este paquete contiene los controladores que gestionan las solicitudes HTTP y proporcionan las vistas correspondientes.

#### Controladores Principales

##### CocheController
- Gestiona operaciones CRUD sobre la entidad `Coche`.
- Anotaciones: `@Path("/coches")`, `@RequestScoped`.
- Métodos:
  - `getCoches()`: Listar todos los coches.
  - `getCocheById(String idCoche)`: Consultar un coche por ID.
  - `insertCoche(CocheForm cocheForm)`: Insertar un nuevo coche.
  - `updateCoche(CocheForm cocheForm)`: Actualizar un coche existente.
  - `updateCocheById(String idCoche, CocheForm cocheForm)`: Actualizar un coche por ID.
  - `deleteCoche(String idCoche)`: Eliminar un coche por ID.

##### MarcaController
- Gestiona operaciones CRUD sobre la entidad `Marca`.
- Anotaciones: `@Path("/{locale}/marcas")`, `@RequestScoped`.
- Métodos:
  - `getMarcas()`: Listar todas las marcas.
  - `getMarcaById(String idMarca)`: Consultar una marca por ID.
  - `insertMarca(MarcaForm marcaForm)`: Insertar una nueva marca.
  - `updateMarca(MarcaForm marcaForm)`: Actualizar una marca.
  - `updateMarcaById(String idMarca, MarcaForm marcaForm)`: Actualizar una marca por ID.
  - `deleteMarca(String idMarca)`: Eliminar una marca por ID.

##### FormsController
- Gestiona formularios dinámicos para operaciones CRUD.
- Métodos:
  - Formularios de inserción, actualización y eliminación para `Coche`.

---

## DTOs (Data Transfer Objects)

### CocheForm
DTO que maneja los datos del formulario de coche con validaciones de Jakarta MVC:
- `marca`, `modelo`: Obligatorios, entre 2 y 100 caracteres.
- `ano`: Año del coche.
- `precio`: Decimal entre 0 y 5.
- `descripcion`: Obligatorio, máximo 100 caracteres.

### MarcaForm
DTO que maneja los datos del formulario de marca:
- `nombre`: Obligatorio, entre 2 y 100 caracteres.
- `pais_origen`: Obligatorio, entre 2 y 100 caracteres.

---

## Acceso a Datos: GatewayDao
Clase encargada de comunicarse con el servicio REST del módulo gateway.

- **Alcance:** `@ApplicationScoped`
- **Dependencias:** Inyección de `Mappers` para conversión entre DTO y entidad.
- **Constante:** `GATEWAY_URI` (http://host.docker.internal:8091)

### Métodos principales

#### Para Coche
- `findCoche()`: GET `/coches`
- `findCocheById(String idCoche)`: GET `/coches/{idCoche}`
- `insertCoche(Coche coche)`: POST `/coches`
- `updateCoche(Coche coche)`: PUT `/coches/{idCoche}`
- `deleteCocheById(String idCoche)`: DELETE `/coches/{idCoche}`

#### Para Marca
- `findMarca()`: GET `/marcas`
- `findMarcaById(String idMarca)`: GET `/marcas/{idMarca}`
- `insertMarca(Marca marca)`: POST `/marcas`
- `updateMarca(Marca marca)`: PUT `/marcas/{idMarca}`
- `deleteMarcaById(String idMarca)`: DELETE `/marcas/{idMarca}`

> Todos los métodos manejan errores mediante `AppException` o `EntityNotFoundException` según corresponda.

---

## Vistas JSP

### Index.jsp
- Página principal con botones para listar coches y marcas.
- Usa **Bootstrap 5** para estilo y disposición responsiva.
- Incluye scripts de **Bootstrap** y **Popper.js**.

### Coches.jsp
- Listado de coches con operaciones CRUD.
- Uso de JSTL (`<c:forEach>`) para iterar sobre la lista de coches.
- Botón para agregar un nuevo coche.
- Tabla estilizada con **Bootstrap** (`table-striped`, `table-hover`).

### Coche.jsp
- Formulario dinámico según la acción (SELECT, INSERT, UPDATE, DELETE) usando JSTL (`<c:choose>`, `<c:when>`).
- Campos de coche (`marca`, `modelo`, `ano`, `precio`, `descripcion`) adaptados según la operación.
- Formularios estilizados con **Bootstrap**.
- Integración de scripts de **Bootstrap** y **Popper.js**.

### Marcas.jsp y Marca.jsp
- Similar a los JSP de coches, adaptados para la entidad `Marca`.
- Incluye internacionalización mediante JSTL y archivos `Strings.properties`:
```properties
tittle.marca = Marca
label.nuevaMarca = Nueva Marca
table.header.marca = Marca
table.header.modelo = Modelo
table.header.operaciones = Operaciones
button.actualizar = Actualizar
button.eliminar = Eliminar
