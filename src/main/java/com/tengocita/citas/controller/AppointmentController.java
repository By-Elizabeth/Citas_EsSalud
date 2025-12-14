package com.tengocita.citas.controller;

import com.tengocita.citas.dto.AppointmentRequestDTO;
import com.tengocita.citas.dto.AppointmentResponseDTO;
import com.tengocita.citas.model.Appointment;
import com.tengocita.citas.service.AppointmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/appointments")
@RequiredArgsConstructor
public class AppointmentController {

    private final AppointmentService service;

    @PostMapping
    public AppointmentResponseDTO crearCita(@RequestBody AppointmentRequestDTO dto) {
        return service.crearCita(dto);
    }

    @GetMapping
    public List<Appointment> getAll(){
        return service.findAll();
    }

    @GetMapping("/paciente/{idPaciente}")
    public List<AppointmentResponseDTO> listarPorPaciente(@PathVariable Long idPaciente) {
        return service.listarPorPaciente(idPaciente);
    }

    @GetMapping("/profesional/{idProfesional}")
    public List<AppointmentResponseDTO> listarPorProfesional(@PathVariable Long idProfesional) {
        return service.listarPorProfesional(idProfesional);
    }

    @PutMapping("/cancelar/{idCita}")
    public String cancelarCita(@PathVariable Long idCita) {
        return service.cancelarCita(idCita);
    }
}
