package com.prova.springboot.dtos.post;

import com.prova.springboot.dtos.usuario.UsuarioResponseDTO;
import com.prova.springboot.entities.Post;

public class PostResponseDTO {
    private String conteudo;
    private UsuarioResponseDTO usuario;

    public PostResponseDTO(Post post) {
        this.conteudo = post.getConteudo();
        this.usuario = new UsuarioResponseDTO(post.getUsuario());
    }

    public String getConteudo() {
        return conteudo;
    }

    public UsuarioResponseDTO getUsuario() {
        return usuario;
    }
}
