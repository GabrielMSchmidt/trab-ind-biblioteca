package com.serratec.trabalho_individual.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

@Embeddable
public class Publicacao {

    @NotBlank(message = "Preencha o campo autor")
    @Size(max = 25, message = "O campo autor não pode ultrapassar 25 caracteres")
    @Column(nullable = false, length = 25)
    private String autor;

    private LocalDate dataPublicacao;

    private String editora;

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public LocalDate getDataPublicacao() {
        return dataPublicacao;
    }

    public void setDataPublicacao(LocalDate dataPublicacao) {
        this.dataPublicacao = dataPublicacao;
    }

    public String getEditora() {
        return editora;
    }

    public void setEditora(String editora) {
        this.editora = editora;
    }
}
