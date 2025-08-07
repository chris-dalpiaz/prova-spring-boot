package com.prova.springboot.controllers;

import com.prova.springboot.entities.Comentario;
import com.prova.springboot.entities.Post;
import com.prova.springboot.repository.ComentarioRepository;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/comentarios")
public class ComentarioController {
    private final ComentarioRepository comentarioRepository;

    public ComentarioController(ComentarioRepository comentarioRepository) {
        this.comentarioRepository = comentarioRepository;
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
    public Comentario criarComentario(@RequestBody Comentario comentario) {
        comentario.setDataCriacao(LocalDate.now());
        this.comentarioRepository.save(comentario);
        return comentario;
    }

}
