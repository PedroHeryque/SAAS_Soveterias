package br.com.saasSoveteria.sorveteria.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record GrupoSaborAcrescimoRequest(
        @NotNull(message = "O acréscimo é obrigatório")
        @PositiveOrZero(message = "O acréscimo não pode ser negativo ")
        BigDecimal acrescimo) {
}
