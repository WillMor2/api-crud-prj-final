package br.senac.rj.api.service;

import br.senac.rj.api.exceptions.ResourceNotFoundException;
import br.senac.rj.api.model.Pais;
import br.senac.rj.api.repository.PaisRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PaisService {

    private final PaisRepository paisRepository;

    public PaisService(PaisRepository paisRepository) {
        this.paisRepository = paisRepository;
    }

    public List<Pais> listarPaises() {
        List<Pais> paises = this.paisRepository.findAll();
        if (paises.isEmpty()) {
            throw new ResourceNotFoundException("Nenhum país cadastrado!");
        }
        return paises;
    }

    public Pais incluirPais(Pais pais) {
        return this.paisRepository.save(pais);
    }

    public Pais buscarPaisPorCodigo(Long codigo) {
        return this.paisRepository.findById(codigo)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "País com o código [" + codigo + "] não encontrado."));
    }

    public void excluirPais(Long codigo) {
        Pais pais = this.paisRepository.findById(codigo)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "País com o código [" + codigo + "] não encontrado para exclusão."));
        this.paisRepository.delete(pais);
    }

    public Pais atualizarPais(Long codigo, Pais paisAtualizado) {
        Pais paisExistente = this.paisRepository.findById(codigo)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "País com o código [" + codigo + "] não encontrado para atualização."));

        // Atualiza os campos permitidos
        paisExistente.setNome(paisAtualizado.getNome());
        paisExistente.setSigla(paisAtualizado.getSigla());

        return this.paisRepository.save(paisExistente);
    }
}
