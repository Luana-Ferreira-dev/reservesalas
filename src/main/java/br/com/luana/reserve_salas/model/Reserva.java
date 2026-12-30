package br.com.luana.reserve_salas.model;


import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "reservas")
public class Reserva {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime inicioReserva;

    private LocalDateTime fimReserva;

    private int quantidadeParticipantes;

    @ManyToOne(fetch = FetchType.LAZY)
    private Usuario usuario;

    @Enumerated(EnumType.STRING)
    private StatusReserva status;

    @ManyToOne(fetch = FetchType.LAZY)
    private Sala sala;

    public Reserva() {}

    public Reserva(Sala sala, Usuario usuario, LocalDateTime inicioReserva,
                   LocalDateTime fimReserva, int quantidadeParticipantes) {

        if (sala.getStatusSala() != StatusSala.ATIVA) {
            throw new IllegalArgumentException("Não é possível reservar uma sala inativa");
        }

        if (!fimReserva.isAfter(inicioReserva)) {
            throw new IllegalArgumentException("O fim deve ser posterior ao início");
        }

        if (quantidadeParticipantes <= 0 || quantidadeParticipantes > sala.getCapacidade()) {
            throw new IllegalArgumentException("Quantidade de participantes inválida para a sala");
        }

        this.sala = sala;
        this.usuario = usuario;
        this.inicioReserva = inicioReserva;
        this.fimReserva = fimReserva;
        this.quantidadeParticipantes = quantidadeParticipantes;
        this.status = StatusReserva.ATIVA;
    }

    public void cancelar() {
        if (status == StatusReserva.CANCELADA) {
            throw new IllegalArgumentException("A reserva já está cancelada");
        }
        status = StatusReserva.CANCELADA;
    }

    public Long getId() {
        return id;
    }

    public LocalDateTime getInicioReserva() {
        return inicioReserva;
    }

    public LocalDateTime getFimReserva() {
        return fimReserva;
    }

    public int getQuantidadeParticipantes() {
        return quantidadeParticipantes;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public StatusReserva getStatus() {
        return status;
    }

    public Sala getSala() {
        return sala;
    }
}
