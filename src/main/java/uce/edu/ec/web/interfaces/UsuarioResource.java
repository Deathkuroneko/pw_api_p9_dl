package uce.edu.ec.web.interfaces;

import jakarta.annotation.security.PermitAll;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import uce.edu.ec.web.aplication.UsuarioService;
import uce.edu.ec.web.aplication.Representation.UsuarioRepresentation;
import uce.edu.ec.web.domain.Usuario;

@Path("/usuarios")
public class UsuarioResource {

    @Inject
    private UsuarioService userSer;

    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    @PermitAll
    public UsuarioRepresentation consultarId(@PathParam("id") Integer id) {
        return this.userSer.consultarId(id);
    }

    @GET
    @Path("/{username}")
    @Produces(MediaType.APPLICATION_JSON)
    @PermitAll
    public Usuario consultarNombre(@PathParam("username") String username) {
        return this.userSer.consultarNombre(username);
    }

}
