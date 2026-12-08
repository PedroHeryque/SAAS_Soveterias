package br.com.saasSoveteria.sorveteria.controller;
import java.util.List;

import br.com.saasSoveteria.sorveteria.dto.ComplementosRequest;
import br.com.saasSoveteria.sorveteria.dto.ComplementosResponse;
import br.com.saasSoveteria.sorveteria.service.ComplementosService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/complementos")
public class ComplementosController {

    private final ComplementosService complementosService;

    public ComplementosController(ComplementosService complementosService) {
        this.complementosService = complementosService;
    }

    @GetMapping
    public List<ComplementosResponse> listar(@RequestHeader("X-Loja-Id") Long lojaId) {
        return complementosService.listar(lojaId).stream()
                .map(ComplementosResponse::de)
                .toList();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ComplementosResponse criar(@RequestHeader("X-Loja-Id") Long lojaId,
                                      @Valid @RequestBody ComplementosRequest request) {
        return ComplementosResponse.de(complementosService.criar(lojaId, request.nome()));
    }
    @GetMapping("/{id}")
    public ComplementosResponse buscar(@RequestHeader("X-Loja-Id") Long lojaId,
                                      @PathVariable Long id ) {
        return ComplementosResponse.de(complementosService.buscar(id, lojaId));
    }
    @PatchMapping("/{id}/desativar")
    public ComplementosResponse desativar(@RequestHeader("X-Loja-Id") Long lojaId,
                                          @PathVariable Long id ) {
        return ComplementosResponse.de(complementosService.desativar(id,lojaId));
    }
    @PatchMapping("/{id}/reativar")
    public ComplementosResponse reativar(@RequestHeader("X-Loja-Id") Long lojaId,
                                         @PathVariable Long id ) {
        return ComplementosResponse.de(complementosService.reativar(id,lojaId));
    }
    @PatchMapping("/{id}/esgotar")
    public ComplementosResponse esgotar(@RequestHeader("X-Loja-Id") Long lojaId,
                                        @PathVariable Long id){
        return ComplementosResponse.de(complementosService.esgotar(id,lojaId));
    }
    @PatchMapping("/{id}/disponibilizar")
    public ComplementosResponse disponabilizar(@RequestHeader("X-Loja-Id") Long lojaId,
                                               @PathVariable Long id){
        return ComplementosResponse.de(complementosService.disponibilizar(id,lojaId));
    }
    @PatchMapping("/{id}/renomear")
    public ComplementosResponse renomear(@RequestHeader("X-Loja-Id") Long lojaId,
                                         @PathVariable Long id,
                                         @Valid @RequestBody ComplementosRequest request) {
        return ComplementosResponse.de(complementosService.renomear(id,lojaId,request.nome()));
    }
}


