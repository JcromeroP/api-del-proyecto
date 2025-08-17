package com.backend_proyecto.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idEmpleado;

    private String dni;
    private String nombres;
    private String apellidos;
    private LocalDate fechaNac;
    private String direccion;
    private String cargo;
    private String usuario;
    private String clave;

    @OneToMany(mappedBy = "usuario")
    private List<Reserva> reservas;

}
