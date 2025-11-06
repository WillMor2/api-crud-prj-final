package br.senac.rj.api.controller;

import br.senac.rj.api.exceptions.ResourceNotFoundException;
import br.senac.rj.api.model.Editora;
import br.senac.rj.api.service.EditoraService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/editora")
public class EditoraController {

    private final EditoraService editoraService;

    public EditoraController(EditoraService editoraService) {
        this.editoraService = editoraService;
    }

    @GetMapping
    public ResponseEntity<?> listarEditoras() {
        try {
            List<Editora> editoras = editoraService.listarEditoras();
            return ResponseEntity.ok(editoras);
        } catch (ResourceNotFoundException rnfe) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(rnfe.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erro ao listar editoras: " + e.getMessage());
        }
    }

    @GetMapping("/{codigo}")
    public ResponseEntity<?> buscarEditoraPorCodigo(@PathVariable Long codigo) {
        try {
            Editora editora = editoraService.buscarEditoraPorCodigo(codigo);
            return ResponseEntity.ok(editora);
        } catch (ResourceNotFoundException rnfe) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(rnfe.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erro ao buscar editora: " + e.getMessage());
        }
    }

    @PostMapping
    public ResponseEntity<?> cadastrarEditora(@RequestBody Editora editora) {
        try {
            Editora nova = editoraService.cadastrarEditora(editora);
            return ResponseEntity.status(HttpStatus.CREATED).body(nova);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Erro ao cadastrar editora: " + e.getMessage());
        }
    }

    @PutMapping("/{codigo}")
    public ResponseEntity<?> atualizarEditora(@PathVariable Long codigo,
                                              @RequestBody Editora editoraAtualizada) {
        try {
            Editora editora = editoraService.atualizarEditora(codigo, editoraAtualizada);
            return ResponseEntity.ok(editora);
        } catch (ResourceNotFoundException rnfe) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(rnfe.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erro ao atualizar editora: " + e.getMessage());
        }
    }

    @DeleteMapping("/{codigo}")
    public ResponseEntity<?> excluirEditora(@PathVariable Long codigo) {
        try {
            editoraService.excluirEditora(codigo);
            return ResponseEntity.ok("Editora com o código [" + codigo + "] excluída com sucesso.");
        } catch (ResourceNotFoundException rnfe) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(rnfe.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erro ao excluir editora: " + e.getMessage());
        }
    }
}