package co.edu.sena.ga_lib_common.dto.home;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class HomeDTO {

    private String mensajeBienvenida;
    private int totalUsuarios;
    private int totalComentarios;
}