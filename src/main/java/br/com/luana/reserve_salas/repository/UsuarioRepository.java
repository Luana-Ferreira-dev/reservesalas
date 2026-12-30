package br.com.luana.reserve_salas.repository;

import br.com.luana.reserve_salas.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;


public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    boolean existsByEmail(String email);


}
