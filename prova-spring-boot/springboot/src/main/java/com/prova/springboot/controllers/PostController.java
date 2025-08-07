package com.prova.springboot.controllers;
import com.prova.springboot.entities.Comentario;
import com.prova.springboot.entities.Curtida;
import com.prova.springboot.entities.Post;
import com.prova.springboot.repository.ComentarioRepository;
import com.prova.springboot.repository.CurtidaRepository;
import com.prova.springboot.repository.PostRepository;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/posts")
public class PostController {

    private final ComentarioRepository comentarioRepository;
    private final PostRepository postRepository;
    private final CurtidaRepository curtidaRepository;

    public PostController(ComentarioRepository comentarioRepository, PostRepository postRepository, CurtidaRepository curtidaRepository) {
        this.comentarioRepository = comentarioRepository;
        this.postRepository = postRepository;
        this.curtidaRepository = curtidaRepository;
    }

    @GetMapping
    public List<Post> listar() {
        return this.postRepository.findAll();
    }

    @GetMapping("/{idPost}")
    public Post buscarPost(@PathVariable Integer idPost) {
        return this.postRepository.findById(idPost).get();
    }

    @PostMapping
    public Post criarPost(@RequestBody Post post) {

        post.setDataCriacao(LocalDate.now());
        this.postRepository.save(post);
        return post;
    }

    @GetMapping("/{idPost}/comentarios")
    public List<Comentario> listarComentarios(@PathVariable Integer idPost) {
        return comentarioRepository.findByPostId(idPost); // Lista os comentarios da postagem
    }

    @GetMapping("/{idPost}/curtidas")
    public List<Curtida> listarCurtidas(@PathVariable Integer idPost) {
        return curtidaRepository.findByPostId(idPost); // Lista as curtidas da postagem
    }
}
