package com.backend_proyecto.repository;

import com.backend_proyecto.entities.Reserva;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReservaRepository extends JpaRepository<Reserva, Integer> {
    
    // Obtener todas las reservas con entidades relacionadas cargadas
    @Query("SELECT r FROM Reserva r " +
           "LEFT JOIN FETCH r.habitacion " +
           "LEFT JOIN FETCH r.huesped " +
           "LEFT JOIN FETCH r.usuario " +
           "ORDER BY r.fechaRegistro DESC")
    List<Reserva> findAllWithRelations();
    
    // Obtener reserva por ID con entidades relacionadas
    @Query("SELECT r FROM Reserva r " +
           "LEFT JOIN FETCH r.habitacion " +
           "LEFT JOIN FETCH r.huesped " +
           "LEFT JOIN FETCH r.usuario " +
           "WHERE r.idReserva = :id")
    Reserva findByIdWithRelations(Integer id);
}
