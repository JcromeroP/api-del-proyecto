package com.backend_proyecto.entities;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Habitacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idHabitacion;

    private String nombreTematica;
    private String pisoUbicacion;
    private Double precioNoche;

    @ManyToOne
    @JoinColumn(name = "tipo_id")
    private TipoHabitacion tipo;

    @OneToMany(mappedBy = "habitacion")
    private List<Reserva> reservas;
}
