package br.com.saasSoveteria.sorveteria.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record SaborRequest(
        @NotBlank(message = "O nome do sabor é obrigatório")
        @Size(max = 60 ,message = "O nome so pode ter no maximo 60 caracteres")
        String nome,
        @NotNull(message = "O grupo do sabor é obrigatório")
        Long grupoSaborId){
}
