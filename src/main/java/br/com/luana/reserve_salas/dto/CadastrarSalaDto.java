package br.com.luana.reserve_salas.dto;

import jakarta.validation.constraints.*;

public record CadastrarSalaDto(
        @NotBlank String nome,
        @NotBlank String descricao,
        @NotNull @Positive Integer capacidade,
        @NotBlank
        @Pattern(regexp = "\\(?\\d{2}\\)?\\s?\\d?\\d{4}-?\\d{4}")
        String telefone,
        @NotBlank
        @Email(regexp = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$",
                message = "Informe um e-mail válido")
        String email
) {
}
