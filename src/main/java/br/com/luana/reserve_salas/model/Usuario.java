package br.com.luana.reserve_salas.model;

import br.com.luana.reserve_salas.dto.CadastrarUsuarioDto;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "usuarios")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    private String sobrenome;

    private String telefone;

    private String email;

    @OneToMany(mappedBy = "usuario")
    private List<Reserva> reservas = new ArrayList<>();

    public Usuario() {
    }

    public Usuario(CadastrarUsuarioDto userDto) {
        this.nome = userDto.nome();
        this.sobrenome = userDto.sobrenome();
        this.telefone = userDto.telefone();
        this.email = userDto.email();
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getSobrenome() {
        return sobrenome;
    }

    public String getTelefone() {
        return telefone;
    }

    public String getEmail() {
        return email;
    }

    public List<Reserva> getReservas() {
        return reservas;
    }
}
