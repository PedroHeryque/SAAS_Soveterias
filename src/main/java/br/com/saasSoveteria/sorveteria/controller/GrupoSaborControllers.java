package br.com.saasSoveteria.sorveteria.controller;

import java.util.List;

import br.com.saasSoveteria.sorveteria.dto.GrupoSaborAcrescimoRequest;
import br.com.saasSoveteria.sorveteria.dto.GrupoSaborNomeRequest;
import br.com.saasSoveteria.sorveteria.dto.GrupoSaborRequest;
import br.com.saasSoveteria.sorveteria.dto.GrupoSaborResponse;
import br.com.saasSoveteria.sorveteria.service.GrupoSaborService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/grupos-sabor")
public class GrupoSaborControllers {
    private final GrupoSaborService grupoSaborService;

    public GrupoSaborControllers(GrupoSaborService grupoSaborService) {
        this.grupoSaborService = grupoSaborService;
    }

    @GetMapping
    public List<GrupoSaborResponse> listar(@RequestHeader("X-Loja-Id") Long lojaId) {
        return grupoSaborService.listar(lojaId).stream()
                .map(GrupoSaborResponse::de)
                .toList();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public GrupoSaborResponse criar(@RequestHeader("X-Loja-Id") Long lojaId,
                                    @Valid @RequestBody GrupoSaborRequest request) {
        return GrupoSaborResponse.de(
                grupoSaborService.criar(lojaId, request.nome(), request.acrescimo()));
    }
    @GetMapping("/{id}")
    public GrupoSaborResponse buscar(@RequestHeader("X-Loja-Id")Long lojaId,
                                     @PathVariable long id) {
        return GrupoSaborResponse.de(grupoSaborService.buscar(lojaId, id));
    }
    @PatchMapping("/{id}/desativar")
    public GrupoSaborResponse desativar(@RequestHeader("X-Loja-Id" ) Long lojaId,
                                        @PathVariable Long id){
        return GrupoSaborResponse.de(grupoSaborService.desativar(lojaId, id));
    }
    @PatchMapping("/{id}/reativar")
    public GrupoSaborResponse reativar(@RequestHeader("X-Loja-Id") Long lojaId,
                                       @PathVariable Long id){
        return GrupoSaborResponse.de(grupoSaborService.reativar(lojaId, id));

    }
    @PatchMapping("/{id}/renomear")
    public GrupoSaborResponse renomear(@RequestHeader("X-Loja-Id") Long lojaId,
                                       @PathVariable Long id,
                                       @Valid @RequestBody GrupoSaborNomeRequest grupoSaborNomeRequest){
        return GrupoSaborResponse.de(grupoSaborService.renomear(id, lojaId, grupoSaborNomeRequest.nome()));
    }
    @PatchMapping("/{id}/acrescimo")
    public GrupoSaborResponse acrescimo(@RequestHeader("X-Loja-Id") Long lojaId,
                                        @PathVariable Long id,
                                        @Valid @RequestBody GrupoSaborAcrescimoRequest grupoSaborAcrescimoRequest){
        return GrupoSaborResponse.de(grupoSaborService.alterarAcrescimo(id,lojaId, grupoSaborAcrescimoRequest.acrescimo()));
    }

}

