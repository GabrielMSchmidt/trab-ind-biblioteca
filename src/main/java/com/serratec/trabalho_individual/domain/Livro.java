package com.serratec.trabalho_individual.domain;

import jakarta.persistence.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "livro")
public class Livro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Preencha o campo título")
    @Size(max = 40, message = "O campo título não pode ultrapassar 40 caracteres")
    @Column(nullable = false, length = 40)
    private String titulo;

    @NotNull(message = "Preencha a quantidade de páginas")
    @Min(value = 1, message = "O mínimo de páginas é 1")
    @Column(nullable = false)
    private Long qtdPaginas;

    @Valid
    @Embedded
    private Publicacao publicacao;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Long getQtdPaginas() {
        return qtdPaginas;
    }

    public void setQtdPaginas(Long qtdPaginas) {
        this.qtdPaginas = qtdPaginas;
    }

    public Publicacao getPublicacao() {
        return publicacao;
    }

    public void setPublicacao(Publicacao publicacao) {
        this.publicacao = publicacao;
    }
}
