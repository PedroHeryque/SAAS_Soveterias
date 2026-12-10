package br.com.saasSoveteria.sorveteria.service;

import java.util.List;

import br.com.saasSoveteria.sorveteria.exception.RecursoNaoEncontradoException;
import br.com.saasSoveteria.sorveteria.exception.RegraDeNegocioException;
import br.com.saasSoveteria.sorveteria.model.Sabor;
import br.com.saasSoveteria.sorveteria.repository.GrupoSaborRepository;
import br.com.saasSoveteria.sorveteria.repository.SaborRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SaborService {

    private static final int NOME_MAX = 60;

    private final SaborRepository saborRepository;
    private final GrupoSaborRepository grupoSaborRepository;

    public SaborService(SaborRepository saborRepository,
                        GrupoSaborRepository grupoSaborRepository) {
        this.saborRepository = saborRepository;
        this.grupoSaborRepository = grupoSaborRepository;
    }

    @Transactional(readOnly = true)
    public List<Sabor> listar(Long lojaId) {
        return saborRepository.findByLojaId(lojaId);
    }

    @Transactional(readOnly = true)
    public Sabor buscar(Long id, Long lojaId) {
        return saborRepository.findByIdAndLojaId(id, lojaId)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Sabor não encontrado."));
    }

    @Transactional
    public Sabor criar(Long lojaId, String nome, Long grupoSaborId) {
        String limpo = validarNome(nome);
        conferirGrupo(grupoSaborId, lojaId);
        if (saborRepository.existsByLojaIdAndNomeIgnoreCase(lojaId, limpo)) {
            throw new RegraDeNegocioException("Já existe um sabor com esse nome.");
        }
        return saborRepository.save(new Sabor(lojaId, grupoSaborId, limpo));
    }

    private void conferirGrupo(Long grupoSaborId, Long lojaId) {
        grupoSaborRepository.findByIdAndLojaId(grupoSaborId, lojaId)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Grupo de sabor não encontrado."));
    }

    private String validarNome(String nome) {
        String limpo = nome == null ? "" : nome.trim();
        if (limpo.isEmpty()) {
            throw new RegraDeNegocioException("O nome do sabor é obrigatório.");
        }
        if (limpo.length() > NOME_MAX) {
            throw new RegraDeNegocioException("O nome pode ter no máximo " + NOME_MAX + " caracteres.");
        }
        return limpo;
    }
}