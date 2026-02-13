package uce.edu.ec.web.aplication;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import uce.edu.ec.web.aplication.Representation.UsuarioRepresentation;
import uce.edu.ec.web.domain.Usuario;
import uce.edu.ec.web.infraestructura.UsuarioRepository;

@ApplicationScoped
public class UsuarioService {

    @Inject
    private UsuarioRepository usuarioRepository;

    private UsuarioRepresentation mapperTo(Usuario us) {
        UsuarioRepresentation real = new UsuarioRepresentation();
        real.Id = us.id;
        real.password = us.password;
        real.role = us.role;
        real.username = real.username;
        return real;
    }

    public UsuarioRepresentation consultarId(Integer id) {
        return this.mapperTo(this.usuarioRepository.findById(id.longValue()));
    }

    public Usuario consultarNombre(String username) {
        return this.usuarioRepository.find("username", username).firstResult();
    }

}
