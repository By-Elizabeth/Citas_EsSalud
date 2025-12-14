package com.tengocita.citas.repository;

import com.tengocita.citas.model.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    boolean existsByIdProfesionalAndFechaHora(Long idProfesional, LocalDateTime fechaHora);

    List<Appointment> findByIdPaciente(Long idPaciente);

    List<Appointment> findByIdProfesional(Long idProfesional);

}
