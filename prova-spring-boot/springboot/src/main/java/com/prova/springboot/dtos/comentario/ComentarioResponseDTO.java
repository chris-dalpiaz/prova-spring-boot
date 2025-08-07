package com.prova.springboot.dtos.comentario;

import com.prova.springboot.dtos.post.PostResponseDTO;
import com.prova.springboot.dtos.usuario.UsuarioResponseDTO;
import com.prova.springboot.entities.Comentario;

public class ComentarioResponseDTO {
    private String texto;
    private UsuarioResponseDTO usuario;
    private PostResponseDTO post;

    public ComentarioResponseDTO(Comentario comentario) {
        this.texto = comentario.getTexto();
        this.usuario = new UsuarioResponseDTO(comentario.getUsuario());
        this.post = new PostResponseDTO(comentario.getPost());
    }

    public PostResponseDTO getPost() {
        return post;
    }

    public String getTexto() {
        return texto;
    }

    public UsuarioResponseDTO getUsuario() {
        return usuario;
    }
}
