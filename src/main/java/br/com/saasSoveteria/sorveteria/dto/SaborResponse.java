package br.com.saasSoveteria.sorveteria.dto;

import br.com.saasSoveteria.sorveteria.model.Sabor;

public record SaborResponse(Long id , String nome, Long grupoSaborId, boolean disponivel, boolean ativo) {
    public  static SaborResponse de(Sabor sabor){
        return new SaborResponse(
                sabor.getId(),
                sabor.getNome(),
                sabor.getGrupoSaborId(),
                sabor.isDisponivel(),
                sabor.isAtivo()
        );
    }
}
