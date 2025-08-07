package com.prova.springboot.dtos.Post;

import com.prova.springboot.entities.Usuario;


import java.time.LocalDate;

public class PostRequestDTO {
    private String conteudo;
    private Integer idUsuario;

    public String getConteudo() {
        return conteudo;
    }

    public Integer getIdUsuario() {
        return idUsuario;
    }
}
