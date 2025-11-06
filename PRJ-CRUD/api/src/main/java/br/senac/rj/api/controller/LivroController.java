package br.senac.rj.api.controller;

import br.senac.rj.api.exceptions.ResourceNotFoundException;
import br.senac.rj.api.model.Livro;
import br.senac.rj.api.service.LivroService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/livros")
public class LivroController {

    private final LivroService livroService;

    public LivroController(LivroService livroService) {
        this.livroService = livroService;
    }


    @GetMapping
    public ResponseEntity<?> listarLivros() {
        try {
            List<Livro> livros = this.livroService.listarLivros();
            return ResponseEntity.ok(livros);
        } catch (ResourceNotFoundException rnfe) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(rnfe.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Erro: " + e.getMessage());
        }
    }


    @GetMapping("/{codigo}")
    public ResponseEntity<?> buscarLivroPorCodigo(@PathVariable Long codigo) {
        try {
            Livro livro = this.livroService.buscarLivroPorCodigo(codigo);
            return ResponseEntity.ok(livro);
        } catch (ResourceNotFoundException rnfe) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(rnfe.getMessage());
        }
    }


    @PostMapping
    public ResponseEntity<?> incluirLivro(@RequestBody Livro livro) {
        try {
            Livro novoLivro = this.livroService.incluirLivro(livro);
            return ResponseEntity.status(HttpStatus.CREATED).body(novoLivro);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Erro ao cadastrar livro: " + e.getMessage());
        }
    }


    @PutMapping("/{codigo}")
    public ResponseEntity<?> atualizarLivro(@PathVariable Long codigo, @RequestBody Livro livro) {
        try {
            Livro livroAtualizado = this.livroService.atualizarLivro(codigo, livro);
            return ResponseEntity.ok(livroAtualizado);
        } catch (ResourceNotFoundException rnfe) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(rnfe.getMessage());
        }
    }


    @DeleteMapping("/{codigo}")
    public ResponseEntity<?> excluirLivro(@PathVariable Long codigo) {
        try {
            this.livroService.excluirLivro(codigo);
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        } catch (ResourceNotFoundException rnfe) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(rnfe.getMessage());
        }
    }
}