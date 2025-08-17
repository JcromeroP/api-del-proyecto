package com.backend_proyecto.entities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;


@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Reserva {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idReserva;

    @Column(name = "fecha_checkin")
    private LocalDate fechaCheckin;

    @Column(name = "fecha_checkout")
    private LocalDate fechaCheckout;

    @Column(name = "cantidad_dias")
    private int cantidadDias;

    @Column(name = "cantidad_personas")
    private int cantidadPersonas;

    @Column(name = "monto_total")
    private double montoTotal;

    @Column(name = "fecha_registro")
    private LocalDate fechaRegistro;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_habitacion")
    @JsonIgnoreProperties({"reservas"})
    private Habitacion habitacion;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_huesped")
    @JsonIgnoreProperties({"reservas"})
    private Huesped huesped;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_empleado")
    @JsonIgnoreProperties({"reservas"})
    private Usuario usuario;
}
