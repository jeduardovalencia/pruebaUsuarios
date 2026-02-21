package co.edu.sena.ga_lib_common.dto.notificaciones;

import lombok.*;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class NotificacionDTO {

    private Long id;
    private String titulo;
    private String mensaje;
    private boolean leida;
    private LocalDateTime fechaEnvio;
}