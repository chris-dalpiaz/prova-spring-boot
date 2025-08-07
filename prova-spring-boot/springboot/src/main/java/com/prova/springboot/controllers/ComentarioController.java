package com.prova.springboot.controllers;

import com.prova.springboot.dtos.comentario.ComentarioRequestDTO;
import com.prova.springboot.dtos.comentario.ComentarioResponseDTO;
import com.prova.springboot.entities.Comentario;
import com.prova.springboot.entities.Post;
import com.prova.springboot.repository.ComentarioRepository;
import com.prova.springboot.repository.PostRepository;
import com.prova.springboot.repository.UsuarioRepository;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/comentarios")
public class ComentarioController {
    private final ComentarioRepository comentarioRepository;
    private final UsuarioRepository usuarioRepository;
    private final PostRepository postRepository;

    public ComentarioController(ComentarioRepository comentarioRepository, UsuarioRepository usuarioRepository, PostRepository postRepository) {
        this.comentarioRepository = comentarioRepository;
        this.usuarioRepository = usuarioRepository;
        this.postRepository = postRepository;
    }

    @GetMapping
    public List<Comentario> listar() {
        return this.comentarioRepository.findAll();
    }

    @GetMapping("/{idComentario}")
    public Comentario buscarComentario(@PathVariable Integer idComentario) {
        return this.comentarioRepository.findById(idComentario).get();
    }

    @PostMapping
    public ComentarioResponseDTO adicionarComentario(@RequestBody ComentarioRequestDTO request) {
        Comentario novo = new Comentario();
        novo.setDataCriacao(LocalDate.now());
        novo.setUsuario(usuarioRepository.findById(request.getIdUsuario()).orElseThrow());
        novo.setPost(postRepository.findById(request.getIdPost()).orElseThrow());
        novo.setTexto(request.getTexto());

        this.comentarioRepository.save(novo);
        return new ComentarioResponseDTO(novo);
    }

}
