package co.edu.sena.ga_lib_common.dto.auth;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoginRequestDTO {

    private String correo;
    private String password;
}