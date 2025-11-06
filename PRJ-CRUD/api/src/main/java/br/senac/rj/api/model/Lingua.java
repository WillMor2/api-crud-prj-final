package br.senac.rj.api.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Data
@Entity
@Table(name = "lingua")
public class Lingua {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long codigo;

    @Column(nullable = false, length = 100)
    private String descricao;

    @OneToMany(mappedBy = "lingua")
    @JsonIgnore
    private List<Livro> livros;

    public Lingua() {
    }

}
