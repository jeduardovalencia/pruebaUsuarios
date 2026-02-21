package co.edu.sena.ga_lib_common.dto.chatbot;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ChatbotRequestDTO {

    private String mensaje;
    private Long usuarioId;
}