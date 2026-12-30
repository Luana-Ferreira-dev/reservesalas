package br.com.luana.reserve_salas.repository;

import br.com.luana.reserve_salas.model.Reserva;
import br.com.luana.reserve_salas.model.StatusReserva;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;


import java.time.LocalDateTime;


public interface ReservaRepository extends JpaRepository<Reserva, Long> {

    boolean existsBySalaIdAndStatusAndInicioReservaLessThanAndFimReservaGreaterThan(
            Long salaId, StatusReserva status,
            LocalDateTime novoFim, LocalDateTime novoInicio
    );

    Page<Reserva> findBySalaIdAndInicioReservaLessThanAndFimReservaGreaterThan(
            Long salaId, LocalDateTime fimPeriodo, LocalDateTime inicioPeriodo,
            Pageable pageable
    );
}
