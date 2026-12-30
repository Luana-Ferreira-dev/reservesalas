package br.com.luana.reserve_salas.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.LocalDateTime;

public record CadastrarReservaDto(
        @NotNull Long idSala,
        @NotNull Long idUsuario,
        @NotNull @Future LocalDateTime inicioReserva,
        @NotNull @Future LocalDateTime fimReserva,
        @NotNull @Positive Integer quantidadeParticipantes
) {}
