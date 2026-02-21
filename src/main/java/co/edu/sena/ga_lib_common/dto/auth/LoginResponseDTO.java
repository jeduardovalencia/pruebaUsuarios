package co.edu.sena.ga_lib_common.dto.auth;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class LoginResponseDTO {

    private String token;
    private String tipo = "Bearer";
    private Long usuarioId;
    private String nombre;
}