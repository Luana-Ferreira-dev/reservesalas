package br.com.luana.reserve_salas.dto;


import br.com.luana.reserve_salas.model.Usuario;

public record UsuarioDto(Long id, String nome, String sobrenome, String telefone, String email) {

    public UsuarioDto(Usuario usuario){
        this(usuario.getId(), usuario.getNome(),  usuario.getSobrenome(), usuario.getTelefone(), usuario.getEmail());
    }
}
