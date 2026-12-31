package br.com.luana.reserve_salas.service;

import br.com.luana.reserve_salas.dto.AtualizarSalaDto;
import br.com.luana.reserve_salas.dto.CadastrarSalaDto;
import br.com.luana.reserve_salas.dto.SalaDto;
import br.com.luana.reserve_salas.exception.RecursoNaoEncontradoException;
import br.com.luana.reserve_salas.exception.RegraDeNegocioException;
import br.com.luana.reserve_salas.model.Sala;
import br.com.luana.reserve_salas.repository.SalaRepository;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SalaService {

    private final SalaRepository salaRepository;

    public SalaService(SalaRepository salaRepository) {
        this.salaRepository = salaRepository;
    }

    @Transactional
    public SalaDto cadastrar(CadastrarSalaDto dto) {
        if (salaRepository.existsByNome(dto.nome())){
            throw new RegraDeNegocioException("Já existe uma sala com esse nome.");
        }

        Sala sala = new Sala(dto);
        salaRepository.save(sala);

        return new SalaDto(sala);
    }

    @Transactional(readOnly = true)
    public Page<SalaDto> listar(Pageable pageable){
        return salaRepository.findAll(pageable)
                .map(SalaDto::new);

    }

    @Transactional(readOnly = true)
    public SalaDto buscarPorId(Long id){
        Sala sala = buscarSala(id);

        return new SalaDto(sala);
    }

    @Transactional
    public SalaDto atualizar(Long id, AtualizarSalaDto dto) {
        Sala sala = buscarSala(id);

        if (salaRepository.existsByNomeAndIdNot(dto.nome(), id)) {
            throw new RegraDeNegocioException("Já existe uma sala com esse nome.");
        }

        sala.atualizar(dto);

        return new SalaDto(sala);
    }

    @Transactional
    public void inativar(Long id) {
        Sala sala = buscarSala(id);

        sala.inativar();
    }

    private Sala buscarSala(Long id) {
        return salaRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Sala não encontrada"));
    }
}
