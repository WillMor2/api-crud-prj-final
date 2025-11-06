package br.senac.rj.api.service;

import br.senac.rj.api.exceptions.ResourceNotFoundException;
import br.senac.rj.api.model.Livro;
import br.senac.rj.api.repository.LivroRepository;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class LivroService {

    private final LivroRepository livroRepository;

    public LivroService(LivroRepository livroRepository) {
        this.livroRepository = livroRepository;
    }

    public List<Livro> listarLivros() {
        List<Livro> livros = this.livroRepository.findAll();
        if (livros.isEmpty()) {
            throw new ResourceNotFoundException("Nenhum livro encontrado!");
        }
        return livros;
    }

    public Livro incluirLivro(Livro livro) {
        return this.livroRepository.save(livro);
    }

    public Livro buscarLivroPorCodigo(Long codigo) {
        return this.livroRepository.findById(codigo)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Livro com o código [" + codigo + "] não encontrado."));
    }

    public Livro atualizarLivro(Long codigo, Livro livroAtualizado) {
        Livro livroExistente = this.livroRepository.findById(codigo)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Livro com o código [" + codigo + "] não encontrado para atualização."));


        livroExistente.setTitulo(livroAtualizado.getTitulo());
        livroExistente.setAutor(livroAtualizado.getAutor());
        livroExistente.setAnoPublicacao(livroAtualizado.getAnoPublicacao());
        livroExistente.setPreco(livroAtualizado.getPreco());
        livroExistente.setEditora(livroAtualizado.getEditora());
        livroExistente.setLingua(livroAtualizado.getLingua());
        livroExistente.setPais(livroAtualizado.getPais());

        return this.livroRepository.save(livroExistente);
    }

    public void excluirLivro(Long codigo) {
        if (!this.livroRepository.existsById(codigo)) {
            throw new ResourceNotFoundException("Livro com o código [" + codigo + "] não encontrado para exclusão.");
        }
        this.livroRepository.deleteById(codigo);
    }
}

