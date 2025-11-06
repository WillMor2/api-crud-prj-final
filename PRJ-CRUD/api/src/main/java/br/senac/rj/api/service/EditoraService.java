package br.senac.rj.api.service;

import br.senac.rj.api.exceptions.ResourceNotFoundException;
import br.senac.rj.api.model.Editora;
import br.senac.rj.api.repository.EditoraRepository;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class EditoraService {

    private final EditoraRepository editoraRepository;

    public EditoraService(EditoraRepository editoraRepository) {
        this.editoraRepository = editoraRepository;
    }

    public Editora cadastrarEditora(Editora editora) {
        return this.editoraRepository.save(editora);
    }

    public List<Editora> listarEditoras() {
        List<Editora> editoras = this.editoraRepository.findAll();
        if (editoras.isEmpty()) {
            throw new ResourceNotFoundException("Nenhuma editora cadastrada.");
        }
        return editoras;
    }

    public Editora buscarEditoraPorCodigo(Long codigo) {
        return this.editoraRepository.findById(codigo)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Editora com o código [" + codigo + "] não encontrada."));
    }

    public void excluirEditora(Long codigo) {
        Editora editora = buscarEditoraPorCodigo(codigo);
        this.editoraRepository.delete(editora);
    }

    public Editora atualizarEditora(Long codigo, Editora editoraAtualizada) {
        Editora editoraExistente = buscarEditoraPorCodigo(codigo);


        editoraExistente.setNome(editoraAtualizada.getNome());

        return this.editoraRepository.save(editoraExistente);
    }
}