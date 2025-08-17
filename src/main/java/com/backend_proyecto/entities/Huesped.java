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
public class Huesped {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idHuesped;

    private String dni;
    private String nombres;
    private String apellidos;
    private LocalDate fechaNac;
    private String direccion;
    private String profesion;

    @OneToMany(mappedBy = "huesped")
    private List<Reserva> reservas;
}
