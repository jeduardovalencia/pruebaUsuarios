package co.edu.sena.ga_lib_common.dto.roles;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RolDTO {

    private Long id;
    private String nombre;
    private String descripcion;
}