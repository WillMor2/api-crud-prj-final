package br.senac.rj.api.controller;

import br.senac.rj.api.exceptions.ResourceNotFoundException;
import br.senac.rj.api.model.Lingua;
import br.senac.rj.api.service.LinguaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/lingua")
public class LinguaController {

    private final LinguaService linguaService;

    public LinguaController(LinguaService linguaService) {
        this.linguaService = linguaService;
    }

    @GetMapping
    public ResponseEntity<?> listarLinguas() {
        try {
            List<Lingua> linguas = linguaService.listarLinguas();
            return ResponseEntity.ok(linguas);
        } catch (ResourceNotFoundException rnfe) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(rnfe.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erro ao listar línguas: " + e.getMessage());
        }
    }

    @GetMapping("/{codigo}")
    public ResponseEntity<?> buscarLinguaPorCodigo(@PathVariable Long codigo) {
        try {
            Lingua lingua = linguaService.buscarLinguaPorCodigo(codigo);
            return ResponseEntity.ok(lingua);
        } catch (ResourceNotFoundException rnfe) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(rnfe.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erro ao buscar língua: " + e.getMessage());
        }
    }

    @PostMapping
    public ResponseEntity<?> cadastrarLingua(@RequestBody Lingua lingua) {
        try {
            Lingua nova = linguaService.cadastrarLingua(lingua);
            return ResponseEntity.status(HttpStatus.CREATED).body(nova);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Erro ao cadastrar língua: " + e.getMessage());
        }
    }

    @PutMapping("/{codigo}")
    public ResponseEntity<?> atualizarLingua(@PathVariable Long codigo, @RequestBody Lingua linguaAtualizada) {
        try {
            Lingua lingua = linguaService.atualizarLingua(codigo, linguaAtualizada);
            return ResponseEntity.ok(lingua);
        } catch (ResourceNotFoundException rnfe) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(rnfe.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erro ao atualizar língua: " + e.getMessage());
        }
    }

    @DeleteMapping("/{codigo}")
    public ResponseEntity<?> excluirLingua(@PathVariable Long codigo) {
        try {
            linguaService.excluirLingua(codigo);
            return ResponseEntity.ok("Língua com o código [" + codigo + "] excluída com sucesso.");
        } catch (ResourceNotFoundException rnfe) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(rnfe.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erro ao excluir língua: " + e.getMessage());
        }
    }
}