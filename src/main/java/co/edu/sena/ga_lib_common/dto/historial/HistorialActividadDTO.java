package co.edu.sena.ga_lib_common.dto.historial;

import lombok.*;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class HistorialDTO {

    private Long id;
    private String accion;
    private String descripcion;
    private LocalDateTime fecha;
}