package br.com.luana.reserve_salas.dto;

import br.com.luana.reserve_salas.model.Sala;
import br.com.luana.reserve_salas.model.StatusSala;

public record SalaDto(Long id, String nome, String descricao, int capacidade, String telefone, String email, StatusSala statusSala) {

    public SalaDto(Sala sala) {
        this(sala.getId(), sala.getNome(), sala.getDescricao(), sala.getCapacidade(),
                sala.getTelefone(), sala.getEmail(), sala.getStatusSala()
        );
    }

}
