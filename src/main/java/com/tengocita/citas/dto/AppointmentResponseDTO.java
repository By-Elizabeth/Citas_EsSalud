package com.tengocita.citas.dto;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AppointmentResponseDTO {

    private Long id;
    private Long idPaciente;
    private Long idProfesional;
    private LocalDateTime fechaHora;
    private String estado;
}
