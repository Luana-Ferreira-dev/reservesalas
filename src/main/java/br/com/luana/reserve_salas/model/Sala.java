package br.com.luana.reserve_salas.model;

import br.com.luana.reserve_salas.dto.AtualizarSalaDto;
import br.com.luana.reserve_salas.dto.CadastrarSalaDto;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "salas")
public class Sala {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String nome;

    private String descricao;

    private int capacidade;

    private String telefone;

    private String email;

    @Enumerated(EnumType.STRING)
    private StatusSala statusSala;

    @OneToMany(mappedBy = "sala")
    private List<Reserva> reservas = new ArrayList<Reserva>();

    public Sala() {
    }

    public Sala(CadastrarSalaDto salaDto) {
        this.nome = salaDto.nome();
        this.descricao = salaDto.descricao();
        this.capacidade = salaDto.capacidade();
        this.telefone = salaDto.telefone();
        this.email = salaDto.email();
        this.statusSala = StatusSala.ATIVA;
    }

    public void atualizar(AtualizarSalaDto salaDto) {
        this.nome = salaDto.nome();
        this.descricao = salaDto.descricao();
        this.capacidade = salaDto.capacidade();
        this.telefone = salaDto.telefone();
        this.email = salaDto.email();
    }

    public void inativar() {
        this.statusSala = StatusSala.INATIVA;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public int getCapacidade() {
        return capacidade;
    }

    public String getTelefone() {
        return telefone;
    }

    public String getEmail() {
        return email;
    }

    public StatusSala getStatusSala() {
        return statusSala;
    }

    public List<Reserva> getReservas() {
        return reservas;
    }
}
