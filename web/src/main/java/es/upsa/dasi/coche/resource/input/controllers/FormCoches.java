package es.upsa.dasi.coche.resource.input.controllers;

import es.upsa.dasi.coche.infraestructure.application.application.FindCocheByIdUseCase;
import es.upsa.dasi.coche.infraestructure.application.application.FindMarcaByIdUseCase;
import es.upsa.dasi.coche.resource.dtos.Action;
import es.upsa.dasi.domain.entities.Coche;
import es.upsa.dasi.domain.entities.Marca;
import es.upsa.dasi.domain.excep.AppException;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.mvc.Controller;
import jakarta.mvc.Models;
import jakarta.mvc.UriRef;
import jakarta.mvc.View;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;

@Path("/forms")
@RequestScoped
public class FormCoches
{
    @Inject
    FindCocheByIdUseCase findCocheByIdUseCase;
    @Inject
    FindMarcaByIdUseCase findMarcaByIdUseCase;

    @Inject
    Models models;



    //Coches
    @GET
    @Path("/update/coche/{idCoche}")
    @Controller
    @UriRef("formUpdateCocheById")
    @View("/jsps/coche.jsp")
    public void formsUpdateCocheById(@PathParam("idCoche") String idCoche) throws AppException
    {
        Coche coche = findCocheByIdUseCase.execute(idCoche);
        models.put("coche", coche);
        models.put("action", Action.UPDATE);

    }

    @GET
    @Path("insert/coche")
    @Controller
    @UriRef("formInsertCoche")
    @View("/jsps/coche.jsp")
    public void formsInsertCoche() throws AppException
    {
        models.put("action", Action.INSERT);

    }

    @GET
    @Path("/delete/coche/{idCoche}")
    @Controller
    @UriRef("formDeleteCocheById")
    @View("/jsps/coche.jsp")
    public void formsDeleteCocheById(@PathParam("idCoche") String idCoche) throws AppException
    {
        Coche coche = findCocheByIdUseCase.execute(idCoche);
        models.put("coche", coche);
        models.put("action", Action.DELETE);
    }




    //Marcas



    @GET
    @Path("/update/marca/{idMarca}")
    @Controller
    @UriRef("formUpdateMarcaById")
    @View("/jsps/marca.jsp")
    public void formsUpdateMarcaById(@PathParam("idMarca") String idMarca) throws AppException
    {
        Marca marca = findMarcaByIdUseCase.execute(idMarca);
        models.put("marca", marca);
        models.put("action", Action.UPDATE);

    }

    @GET
    @Path("insert/marca")
    @Controller
    @UriRef("formInsertMarca")
    @View("/jsps/marca.jsp")
    public void formsInsertMarca() throws AppException
    {
        models.put("action", Action.INSERT);

    }

    @GET
    @Path("/delete/marca/{idMarca}")
    @Controller
    @UriRef("formDeleteMarcaById")
    @View("/jsps/marca.jsp")
    public void formsDeleteMarcaById(@PathParam("idMarca") String idMarca) throws AppException
    {
        Marca marca = findMarcaByIdUseCase.execute(idMarca);
        models.put("marca", marca);
        models.put("action", Action.DELETE);
    }

}