package br.com.saasSoveteria.sorveteria.service;

import br.com.saasSoveteria.sorveteria.dto.GrupoSaborRequest;
import br.com.saasSoveteria.sorveteria.dto.GrupoSaborResponse;
import br.com.saasSoveteria.sorveteria.exception.RecursoNaoEncontradoException;
import br.com.saasSoveteria.sorveteria.exception.RegraDeNegocioException;
import br.com.saasSoveteria.sorveteria.model.GrupoSabor;
import br.com.saasSoveteria.sorveteria.model.Loja;
import br.com.saasSoveteria.sorveteria.repository.GrupoSaborRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

import javax.sound.midi.MidiMessage;
import java.math.BigDecimal;
import java.util.List;

@Service
public class GrupoSaborService {
    private static final int NOME_MAX =60;

    private final GrupoSaborRepository grupoSaborRepository;

    public GrupoSaborService(GrupoSaborRepository grupoSaborRepository){
        this.grupoSaborRepository = grupoSaborRepository;
    }

    @Transactional(readOnly = true)
    public List<GrupoSabor> listar(Long lojaId){
        return grupoSaborRepository.findByLojaId(lojaId);
    }
    @Transactional(readOnly= true)
    public GrupoSabor buscar(Long id, Long lojaId){
        return grupoSaborRepository.findByIdAndLojaId(id,lojaId)
                .orElseThrow(()-> new RecursoNaoEncontradoException("Grupo de sabor não encontrado"));
    }
    @Transactional
    public GrupoSabor criar(Long lojaId, String nome, BigDecimal acrescimo){
        String limpo = validarNome(nome);
        validarAcresimo(acrescimo);
        if(grupoSaborRepository.existsByLojaIdAndNomeIgnoreCase(lojaId,limpo)){
            throw new RegraDeNegocioException("Já existe um grupo de sabor com esse nome");
        }
        return grupoSaborRepository.save(new GrupoSabor(lojaId,limpo,acrescimo));
    }
    @Transactional
    public GrupoSabor reativar(Long id, Long lojaId){
        GrupoSabor grupoSabor = buscar(id, lojaId);
        grupoSabor.setAtivo(true);
        return grupoSabor;
    }
    @Transactional
    public GrupoSabor desativar(Long id,Long lojaId){
        GrupoSabor grupoSabor= buscar(id,lojaId);
        grupoSabor.setAtivo(false);
        return grupoSabor;
    }

    @Transactional
    public GrupoSabor renomear(Long id, Long lojaId,String nome){
        GrupoSabor grupoSabor= buscar(id,lojaId);
        String limpo = validarNome(nome);
        if(grupoSaborRepository.existsByLojaIdAndNomeIgnoreCaseAndIdNot(lojaId,limpo,id)){
            throw new RegraDeNegocioException("Já existe um grupo de sabor com esse nome.");
        }
        grupoSabor.setNome(limpo);
        return grupoSabor;

    }
    @Transactional
    public GrupoSabor alterarAcrescimo(Long id, Long lojaId,BigDecimal acrescimo){
        GrupoSabor grupoSabor= buscar(id,lojaId);
        validarAcresimo(acrescimo);
        grupoSabor.setAcrescimo(acrescimo);
        return grupoSabor;
    }

    private String validarNome(String nome) {
        String limpo = nome == null ? "" : nome.trim();
        if (limpo.isEmpty()) {
            throw new RegraDeNegocioException("O nome da categoria é obrigatório.");
        }
        if (limpo.length() > NOME_MAX) {
            throw new RegraDeNegocioException("O nome pode ter no máximo " + NOME_MAX + " caracteres.");
        }
        return limpo;
    }
    private BigDecimal validarAcresimo(BigDecimal acrescimo) {
        if (acrescimo == null || acrescimo.compareTo(BigDecimal.ZERO) < 0) {
            throw new RegraDeNegocioException("O acrescimo não pode ser negativo.");
        }
        return acrescimo;
    }

}

