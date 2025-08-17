package com.backend_proyecto.service.impl;

import com.backend_proyecto.entities.Reserva;
import com.backend_proyecto.repository.HabitacionRepository;
import com.backend_proyecto.repository.HuespedRepository;
import com.backend_proyecto.repository.ReservaRepository;
import com.backend_proyecto.repository.UsuarioRepository;
import com.backend_proyecto.service.ReservaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class ReservaServiceImpl implements ReservaService {

    @Autowired
    private ReservaRepository reservaRepository;

    @Autowired
    private HabitacionRepository habitacionRepository;

    @Autowired
    private HuespedRepository huespedRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Override
    public List<Reserva> obtenerTodas() {
        return reservaRepository.findAllWithRelations();
    }

    @Override
    public Reserva obtenerPorId(Integer id) {
        return reservaRepository.findByIdWithRelations(id);
    }

    @Override
    @Transactional
    public Reserva guardar(Reserva reserva) {
        try {
            // Validaciones básicas pero menos estrictas
            if (reserva.getFechaCheckin() == null || reserva.getFechaCheckout() == null) {
                throw new IllegalArgumentException("Las fechas de check-in y check-out son obligatorias");
            }

            if (reserva.getFechaCheckin().isAfter(reserva.getFechaCheckout())) {
                throw new IllegalArgumentException("La fecha de check-in no puede ser posterior a la de check-out");
            }

            // REMOVIDA: Validación de fechas pasadas para permitir reservas históricas
            // if (reserva.getFechaCheckin().isBefore(LocalDate.now())) {
            //     throw new IllegalArgumentException("La fecha de check-in no puede ser anterior a hoy");
            // }

            if (reserva.getCantidadPersonas() <= 0 || reserva.getCantidadPersonas() > 10) {
                throw new IllegalArgumentException("La cantidad de personas debe estar entre 1 y 10");
            }

            if (reserva.getMontoTotal() <= 0) {
                throw new IllegalArgumentException("El monto total debe ser mayor a 0");
            }

            // Validar que la habitación existe
            if (reserva.getHabitacion() != null && reserva.getHabitacion().getIdHabitacion() != null) {
                if (!habitacionRepository.existsById(reserva.getHabitacion().getIdHabitacion())) {
                    throw new IllegalArgumentException("La habitación especificada no existe");
                }
            }

            // Validar que el huésped existe
            if (reserva.getHuesped() != null && reserva.getHuesped().getIdHuesped() != null) {
                if (!huespedRepository.existsById(reserva.getHuesped().getIdHuesped())) {
                    throw new IllegalArgumentException("El huésped especificado no existe");
                }
            }

            // Validar que el usuario/empleado existe
            if (reserva.getUsuario() != null && reserva.getUsuario().getIdEmpleado() != null) {
                if (!usuarioRepository.existsById(reserva.getUsuario().getIdEmpleado())) {
                    throw new IllegalArgumentException("El empleado especificado no existe");
                }
            }

            // Establecer fecha de registro si no está establecida
            if (reserva.getFechaRegistro() == null) {
                reserva.setFechaRegistro(LocalDate.now());
            }

            // Calcular cantidad de días si no está establecida
            if (reserva.getCantidadDias() <= 0) {
                long dias = java.time.temporal.ChronoUnit.DAYS.between(
                    reserva.getFechaCheckin(), 
                    reserva.getFechaCheckout()
                );
                reserva.setCantidadDias((int) dias);
            }

            return reservaRepository.save(reserva);
        } catch (Exception e) {
            throw new RuntimeException("Error al guardar la reserva: " + e.getMessage(), e);
        }
    }

    @Override
    @Transactional
    public Reserva actualizarPorId(Integer id, Reserva reservaActualizada) {
        return reservaRepository.findById(id).map(reservaExistente -> {
            try {
                // Validaciones básicas pero menos estrictas
                if (reservaActualizada.getFechaCheckin() != null) {
                    if (reservaActualizada.getFechaCheckout() != null && 
                        reservaActualizada.getFechaCheckin().isAfter(reservaActualizada.getFechaCheckout())) {
                        throw new IllegalArgumentException("La fecha de check-in no puede ser posterior a la de check-out");
                    }
                    reservaExistente.setFechaCheckin(reservaActualizada.getFechaCheckin());
                }

                if (reservaActualizada.getFechaCheckout() != null) {
                    reservaExistente.setFechaCheckout(reservaActualizada.getFechaCheckout());
                }

                if (reservaActualizada.getCantidadDias() > 0) {
                    reservaExistente.setCantidadDias(reservaActualizada.getCantidadDias());
                }

                if (reservaActualizada.getCantidadPersonas() > 0) {
                    reservaExistente.setCantidadPersonas(reservaActualizada.getCantidadPersonas());
                }

                if (reservaActualizada.getMontoTotal() > 0) {
                    reservaExistente.setMontoTotal(reservaActualizada.getMontoTotal());
                }

                // Cargar habitacion existente por id
                if (reservaActualizada.getHabitacion() != null && reservaActualizada.getHabitacion().getIdHabitacion() != null) {
                    Integer idHabitacion = reservaActualizada.getHabitacion().getIdHabitacion();
                    habitacionRepository.findById(idHabitacion).ifPresent(reservaExistente::setHabitacion);
                }

                // Cargar huésped existente por id
                if (reservaActualizada.getHuesped() != null && reservaActualizada.getHuesped().getIdHuesped() != null) {
                    Integer idHuesped = reservaActualizada.getHuesped().getIdHuesped();
                    huespedRepository.findById(idHuesped).ifPresent(reservaExistente::setHuesped);
                }

                // Cargar usuario existente por id
                if (reservaActualizada.getUsuario() != null && reservaActualizada.getUsuario().getIdEmpleado() != null) {
                    Integer idUsuario = reservaActualizada.getUsuario().getIdEmpleado();
                    usuarioRepository.findById(idUsuario).ifPresent(reservaExistente::setUsuario);
                }

                return reservaRepository.save(reservaExistente);
            } catch (Exception e) {
                throw new RuntimeException("Error al actualizar la reserva: " + e.getMessage(), e);
            }
        }).orElse(null);
    }

    @Override
    @Transactional
    public void eliminar(Integer id) {
        try {
            if (!reservaRepository.existsById(id)) {
                throw new IllegalArgumentException("La reserva con ID " + id + " no existe");
            }
            reservaRepository.deleteById(id);
        } catch (Exception e) {
            throw new RuntimeException("Error al eliminar la reserva: " + e.getMessage(), e);
        }
    }
}