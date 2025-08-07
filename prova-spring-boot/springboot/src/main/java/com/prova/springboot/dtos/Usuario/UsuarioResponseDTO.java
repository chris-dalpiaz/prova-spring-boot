package com.prova.springboot.dtos.Usuario;

import com.prova.springboot.entities.Usuario;

import java.time.LocalDate;

public class UsuarioResponseDTO {
    private String nome;
    private String email;

    public UsuarioResponseDTO(Usuario usuario) {
        this.nome = usuario.getNome();
        this.email = usuario.getEmail();
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }
}
