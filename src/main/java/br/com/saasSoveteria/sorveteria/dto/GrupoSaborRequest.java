package br.com.saasSoveteria.sorveteria.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record GrupoSaborRequest(
        @NotBlank(message = "O nome do grupo é obrigatório")
        @Size(max = 60 , message = "O nome so pode ter no máximo 60 caracteres")
        String nome,
        @NotNull(message = "O acréscimo é obrigatório")
        @PositiveOrZero(message = "O acréscimo não pode ser negativo")
        BigDecimal acrescimo) {

}
