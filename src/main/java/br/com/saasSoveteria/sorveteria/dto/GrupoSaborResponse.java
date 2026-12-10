package br.com.saasSoveteria.sorveteria.dto;

import br.com.saasSoveteria.sorveteria.model.GrupoSabor;

import java.math.BigDecimal;

public record GrupoSaborResponse(Long id , String nome , BigDecimal acrescimo,boolean ativo) {
    public static GrupoSaborResponse de(GrupoSabor grupo ){
        return  new GrupoSaborResponse(
                grupo.getId(),
                grupo.getNome(),
                grupo.getAcrescimo(),
                grupo.isAtivo()
        );
    }
}
