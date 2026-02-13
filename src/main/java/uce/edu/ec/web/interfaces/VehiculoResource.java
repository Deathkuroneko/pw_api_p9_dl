package uce.edu.ec.web.interfaces;

import java.util.List;

import jakarta.annotation.security.PermitAll;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import uce.edu.ec.web.aplication.VehiculoService;
import uce.edu.ec.web.aplication.Representation.VehiculosRepresentation;

@Path("/vehiculo")
public class VehiculoResource {

    @Inject
    private VehiculoService veSer;

    @POST
    @Path("")
    @Consumes(MediaType.APPLICATION_JSON)
    @PermitAll
    public void crearvehículo(VehiculosRepresentation vrp){
        this.veSer.crearvehículo(vrp);
    }


    @GET
    @Path("")
    @Produces(MediaType.APPLICATION_JSON)
    @PermitAll
    public List<VehiculosRepresentation> consultarVehiculo(){
        return this.veSer.listaVehiculos();
    }
    
}
