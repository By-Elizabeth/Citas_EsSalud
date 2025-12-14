package com.tengocita.citas.service;

import com.tengocita.citas.dto.AppointmentRequestDTO;
import com.tengocita.citas.dto.AppointmentResponseDTO;
import com.tengocita.citas.exception.HorarioNoDisponibleException;
import com.tengocita.citas.model.Appointment;
import com.tengocita.citas.repository.AppointmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AppointmentService {

    private final AppointmentRepository repository;

    public List<Appointment> findAll(){
        return repository.findAll();
    }

    // Crear cita
    public AppointmentResponseDTO crearCita(AppointmentRequestDTO dto) {

        // Validar disponibilidad del profesional
        if (repository.existsByIdProfesionalAndFechaHora(dto.getIdProfesional(), dto.getFechaHora())) {
            throw new HorarioNoDisponibleException("El profesional no está disponible en ese horario.");
        }

        Appointment appointment = new Appointment();
        appointment.setIdPaciente(dto.getIdPaciente());
        appointment.setIdProfesional(dto.getIdProfesional());
        appointment.setFechaHora(dto.getFechaHora());
        appointment.setEstado("PENDIENTE");

        Appointment guardado = repository.save(appointment);

        return new AppointmentResponseDTO(
                guardado.getId(),
                guardado.getIdPaciente(),
                guardado.getIdProfesional(),
                guardado.getFechaHora(),
                guardado.getEstado()
        );
    }

    // Listar citas de un paciente
    public List<AppointmentResponseDTO> listarPorPaciente(Long idPaciente) {
        return repository.findByIdPaciente(idPaciente)
                .stream()
                .map(c -> new AppointmentResponseDTO(
                        c.getId(),
                        c.getIdPaciente(),
                        c.getIdProfesional(),
                        c.getFechaHora(),
                        c.getEstado()
                ))
                .collect(Collectors.toList());
    }

    // Listar citas de un profesional
    public List<AppointmentResponseDTO> listarPorProfesional(Long idProfesional) {
        return repository.findByIdProfesional(idProfesional)
                .stream()
                .map(c -> new AppointmentResponseDTO(
                        c.getId(),
                        c.getIdPaciente(),
                        c.getIdProfesional(),
                        c.getFechaHora(),
                        c.getEstado()
                ))
                .collect(Collectors.toList());
    }

    // Cancelar cita
    public String cancelarCita(Long idCita) {
        Appointment cita = repository.findById(idCita)
                .orElseThrow(() -> new RuntimeException("La cita no existe."));

        cita.setEstado("CANCELADA");
        repository.save(cita);

        return "Cita cancelada correctamente";
    }
}
