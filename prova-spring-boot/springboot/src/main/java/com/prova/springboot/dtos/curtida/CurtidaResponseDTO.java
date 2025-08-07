package com.prova.springboot.dtos.curtida;

import com.prova.springboot.dtos.post.PostResponseDTO;
import com.prova.springboot.dtos.usuario.UsuarioResponseDTO;
import com.prova.springboot.entities.Curtida;

public class CurtidaResponseDTO {
    private UsuarioResponseDTO usuario;
    private PostResponseDTO post;

    public CurtidaResponseDTO(Curtida curtida) {
        this.usuario = new UsuarioResponseDTO(curtida.getUsuario());
        this.post = new PostResponseDTO(curtida.getPost());
    }

    public UsuarioResponseDTO getUsuario() {
        return usuario;
    }

    public PostResponseDTO getPost() {
        return post;
    }
}