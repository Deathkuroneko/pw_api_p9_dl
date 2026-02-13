package uce.edu.ec.web.domain;

import java.time.LocalDate;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name="vehiculos")
@SequenceGenerator(name = "vehi_seq", sequenceName = "vehi_seq", allocationSize = 1)
public class Vehiculo extends PanacheEntityBase{

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "vehi_seq")
    public Integer id;
    public String marca;
    public String modelo;
    public String chasis;
    public LocalDate fechaDeFabricacion;
    public LocalDate fechaDeMatricula;
        
}
