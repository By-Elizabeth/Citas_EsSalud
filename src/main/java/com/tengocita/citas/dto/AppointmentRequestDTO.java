package com.tengocita.citas.dto;

import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AppointmentRequestDTO {

    private Long idPaciente;
    private Long idProfesional;
    private LocalDateTime fechaHora;
}
