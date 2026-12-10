package br.com.saasSoveteria.sorveteria.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record GrupoSaborNomeRequest(
        @NotBlank(message = "O nome do grupo é obrigatório ")
        @Size(max = 60 , message = "O nome so pode ter maximo 60 caracteres")
        String nome) {

}
