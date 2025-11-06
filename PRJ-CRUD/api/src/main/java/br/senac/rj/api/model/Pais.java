package br.senac.rj.api.model;

import jakarta.persistence.*;

@Entity
@Table(name = "pais")
public class Pais {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long codigo; // identificador primário

    @Column(nullable = false, length = 100)
    private String nome; // nome completo do país

    @Column(nullable = false, length = 5)
    private String sigla; // sigla do país (ex: BR, AR, PT)

    // Construtor padrão
    public Pais() {}

    // Construtor opcional (pode ser útil em testes)
    public Pais(Long codigo, String nome, String sigla) {
        this.codigo = codigo;
        this.nome = nome;
        this.sigla = sigla;
    }

    // Getters e Setters
    public Long getCodigo() {
        return codigo;
    }

    public void setCodigo(Long codigo) {
        this.codigo = codigo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getSigla() {
        return sigla;
    }

    public void setSigla(String sigla) {
        this.sigla = sigla;
    }
}