package br.com.saasSoveteria.sorveteria.controller;
import java.util.List;

import br.com.saasSoveteria.sorveteria.dto.ComplementosRequest;
import br.com.saasSoveteria.sorveteria.dto.ComplementosResponse;
import br.com.saasSoveteria.sorveteria.service.ComplementosService;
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
}


