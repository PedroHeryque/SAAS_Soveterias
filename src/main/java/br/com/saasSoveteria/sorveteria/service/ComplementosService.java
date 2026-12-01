package br.com.saasSoveteria.sorveteria.service;

import br.com.saasSoveteria.sorveteria.exception.RecursoNaoEncontradoException;
import br.com.saasSoveteria.sorveteria.exception.RegraDeNegocioException;
import br.com.saasSoveteria.sorveteria.model.Complemento;
import org.springframework.stereotype.Service;
import br.com.saasSoveteria.sorveteria.repository.ComplementosRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
@Service
public class ComplementosService {

    private static final int MAX_NOME = 60;

    private ComplementosRepository complementosRepository;

    public ComplementosService(ComplementosRepository complementosRepository) {
        this.complementosRepository = complementosRepository;
    }

    @Transactional(readOnly = true)
    public List<Complemento> listar(Long lojaId) {
        return complementosRepository.findByLojaId(lojaId);
    }

    @Transactional(readOnly = true)
    public Complemento buscar(Long id, Long lojaId) {
        return complementosRepository.findByIdAndLojaId(id, lojaId).orElseThrow(
                () -> new RecursoNaoEncontradoException("Complemento não encontrado."));
    }

    @Transactional
    public Complemento criar(Long lojaId, String nome) {
        String limpo = validarNome(nome);
        if (complementosRepository.existsByLojaIdAndNomeIgnoreCase(lojaId, limpo)) {
            throw new RegraDeNegocioException("Já existe um complemento com esse nome.");
        }
        return complementosRepository.save(new Complemento(lojaId, limpo));
    }
    @Transactional
    public Complemento desativar(Long id, Long lojaId){
        Complemento complemento = buscar(id, lojaId);
        complemento.setAtivo(false);
        return complemento;
    }
    @Transactional
    public Complemento reativar(Long id , Long lojaId){
        Complemento complemento = buscar(id,lojaId);
        complemento.setAtivo(true);
        return complemento;
    }
    @Transactional
    public Complemento esgotar(Long id, Long lojaId){
        Complemento complemento = buscar(id, lojaId);
        complemento.setDisponivel(false);
        return complemento;
    }
    @Transactional
    public Complemento disponibilizar(Long id, Long lojaId){
        Complemento complemento = buscar(id, lojaId);
        complemento.setDisponivel(true);
        return complemento;
    }
    @Transactional
    public Complemento renomear(Long id, Long lojaId, String nome) {
        Complemento complemento = buscar(id, lojaId);
        String limpo = validarNome(nome);
        if (complementosRepository.existsByLojaIdAndNomeIgnoreCaseAndIdNot(lojaId, limpo, id)) {
            throw new RegraDeNegocioException("Já existe um complemento com esse nome.");
        }
        complemento.setNome(limpo);
        return complemento;
    }

    private String validarNome(String nome) {
        String limpo = nome == null ? "" : nome.trim();
        if (limpo.isEmpty()) {
            throw new RegraDeNegocioException("O nome do complemento é obrigatório.");
        }
        if (limpo.length() > MAX_NOME) {
            throw new RegraDeNegocioException("O nome pode ter no máximo " + MAX_NOME + " caracteres.");
        }
        return limpo;
    }

}
