package br.com.luana.reserve_salas.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record CadastrarUsuarioDto(
        @NotBlank String nome,
        @NotBlank String sobrenome,
        @NotBlank
        @Pattern(regexp = "\\(?\\d{2}\\)?\\s?\\d?\\d{4}-?\\d{4}",
                message = "Informe um telefone válido")
        String telefone,
        @NotBlank
        @Email(
                regexp = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$",
                message = "Informe um e-mail válido"
        )
        String email
) {
}
