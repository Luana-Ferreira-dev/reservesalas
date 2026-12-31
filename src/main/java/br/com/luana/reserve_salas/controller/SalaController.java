package br.com.luana.reserve_salas.controller;

import br.com.luana.reserve_salas.dto.AtualizarSalaDto;
import br.com.luana.reserve_salas.dto.CadastrarSalaDto;
import br.com.luana.reserve_salas.dto.SalaDto;
import br.com.luana.reserve_salas.service.SalaService;
import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.net.URI;

@RestController
@RequestMapping("/api/v1/salas")
public class SalaController {

    private final SalaService salaService;

    public SalaController(SalaService salaService) {
        this.salaService = salaService;
    }

    @PostMapping
    public ResponseEntity<SalaDto> cadastrar(@RequestBody @Valid CadastrarSalaDto dto) {
        SalaDto sala = salaService.cadastrar(dto);

        URI uri = URI.create("/api/v1/salas/" + sala.id());
        return ResponseEntity.created(uri).body(sala);
    }

    @GetMapping
    public ResponseEntity<Page<SalaDto>> listar (Pageable pageable){
        return ResponseEntity.ok(salaService.listar(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<SalaDto> buscarPorId(@PathVariable Long id){
        return ResponseEntity.ok(salaService.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SalaDto> atualizar(@PathVariable Long id,
                                              @RequestBody @Valid AtualizarSalaDto dto){
        return  ResponseEntity.ok(salaService.atualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> inativar(@PathVariable Long id){
        salaService.inativar(id);
        return ResponseEntity.noContent().build();
    }
}
