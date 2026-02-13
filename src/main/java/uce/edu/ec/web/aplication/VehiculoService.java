package uce.edu.ec.web.aplication;

import java.util.ArrayList;
import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import uce.edu.ec.web.aplication.Representation.VehiculosRepresentation;
import uce.edu.ec.web.domain.Vehiculo;
import uce.edu.ec.web.infraestructura.VehiculoRepository;

@ApplicationScoped
public class VehiculoService {

    @Inject
    private VehiculoRepository vehiRepo;

    private VehiculosRepresentation mapperToRp(Vehiculo ve) {

        VehiculosRepresentation real = new VehiculosRepresentation();
        real.id = ve.id;
        real.marca = ve.marca;
        real.modelo = ve.modelo;
        real.chasis = ve.chasis;
        real.fechaDeFabricacion = ve.fechaDeFabricacion;
        real.fechaDeMatricula = ve.fechaDeMatricula;

        return real;
    }

    private Vehiculo mapperTo(VehiculosRepresentation vrp) {

        Vehiculo real = new Vehiculo();
        real.id = vrp.id;
        real.chasis = vrp.chasis;
        real.modelo = vrp.modelo;
        real.marca = vrp.marca;
        real.fechaDeFabricacion = vrp.fechaDeFabricacion;
        real.fechaDeMatricula = vrp.fechaDeMatricula;

        return real;
    }

    @Transactional
    public void crearvehículo(VehiculosRepresentation vrp) {
        this.vehiRepo.persist(this.mapperTo(vrp));
    }

    public List<VehiculosRepresentation> listaVehiculos() {
        List<VehiculosRepresentation> listado = new ArrayList<>();
        for (Vehiculo ve : this.vehiRepo.listAll()) {
            listado.add(mapperToRp(ve));
        }
        return listado;
    }

}
