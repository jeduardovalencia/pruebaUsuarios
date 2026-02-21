package co.edu.sena.ga_lib_common.dto.comentarios;

import lombok.*;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ComentarioDTO {

    private Long id;
    private String contenido;
    private Long usuarioId;
    private LocalDateTime fecha;
}