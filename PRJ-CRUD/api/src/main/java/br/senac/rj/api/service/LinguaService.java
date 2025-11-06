package br.senac.rj.api.service;

import br.senac.rj.api.exceptions.ResourceNotFoundException;
import br.senac.rj.api.model.Lingua;
import br.senac.rj.api.repository.LinguaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LinguaService {

    private final LinguaRepository linguaRepository;

    public LinguaService(LinguaRepository linguaRepository) {
        this.linguaRepository = linguaRepository;
    }

    public List<Lingua> listarLinguas() {
        List<Lingua> linguas = this.linguaRepository.findAll();
        if (linguas.isEmpty()) {
            throw new ResourceNotFoundException("Nenhuma língua cadastrada!");
        }
        return linguas;
    }

    public Lingua cadastrarLingua(Lingua lingua) {
        return this.linguaRepository.save(lingua);
    }

    public Lingua buscarLinguaPorCodigo(Long codigo) {
        return this.linguaRepository.findById(codigo)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Idioma com o código [" + codigo + "] não encontrado."));
    }

    public Lingua atualizarLingua(Long codigo, Lingua linguaAtualizada) {
        Lingua linguaExistente = this.linguaRepository.findById(codigo)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Não foi possível atualizar. Idioma com o código [" + codigo + "] não encontrado."));

        linguaExistente.setDescricao(linguaAtualizada.getDescricao());

        return this.linguaRepository.save(linguaExistente);
    }

    public void excluirLingua(Long codigo) {
        Lingua lingua = this.linguaRepository.findById(codigo)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Idioma com o código [" + codigo + "] não encontrado para exclusão."));
        this.linguaRepository.delete(lingua);
    }
}
