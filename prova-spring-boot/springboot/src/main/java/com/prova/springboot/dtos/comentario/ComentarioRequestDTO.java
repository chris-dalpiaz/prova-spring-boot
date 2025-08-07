package com.prova.springboot.dtos.comentario;

import com.prova.springboot.entities.Usuario;

public class ComentarioRequestDTO {
    private String texto;
    private Integer idUsuario;
    private Integer idPost;

    public String getTexto() {
        return texto;
    }

    public Integer getIdUsuario() {
        return idUsuario;
    }

    public Integer getIdPost() {
        return idPost;
    }
}
