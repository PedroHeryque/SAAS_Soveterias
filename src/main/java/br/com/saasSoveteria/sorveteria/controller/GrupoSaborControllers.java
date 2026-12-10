package br.com.saasSoveteria.sorveteria.controller;

import java.util.List;

import br.com.saasSoveteria.sorveteria.dto.GrupoSaborRequest;
import br.com.saasSoveteria.sorveteria.dto.GrupoSaborResponse;
import br.com.saasSoveteria.sorveteria.service.GrupoSaborService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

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
}
