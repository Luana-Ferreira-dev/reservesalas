package br.com.luana.reserve_salas.dto;

import br.com.luana.reserve_salas.model.Reserva;
import br.com.luana.reserve_salas.model.StatusReserva;

import java.time.LocalDateTime;

public record ReservaDto(Long id, Long idSala, Long idUsuario, LocalDateTime inicioReserva,
                         LocalDateTime fimReserva, int quantidadeParticipantes, StatusReserva status) {

    public ReservaDto(Reserva reserva) {
        this(reserva.getId(), reserva.getSala().getId(), reserva.getUsuario().getId(),
                reserva.getInicioReserva(), reserva.getFimReserva(),
                reserva.getQuantidadeParticipantes(), reserva.getStatus()
        );
    }

}
