package com.prova.springboot.controllers;
import com.prova.springboot.dtos.Post.PostRequestDTO;
import com.prova.springboot.dtos.Post.PostResponseDTO;
import com.prova.springboot.dtos.Usuario.UsuarioResponseDTO;
import com.prova.springboot.entities.Comentario;
import com.prova.springboot.entities.Curtida;
import com.prova.springboot.entities.Post;
import com.prova.springboot.entities.Usuario;
import com.prova.springboot.repository.ComentarioRepository;
import com.prova.springboot.repository.CurtidaRepository;
import com.prova.springboot.repository.PostRepository;
import com.prova.springboot.repository.UsuarioRepository;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/posts")
public class PostController {

    private final ComentarioRepository comentarioRepository;
    private final PostRepository postRepository;
    private final CurtidaRepository curtidaRepository;
    private final UsuarioRepository usuarioRepository;

    public PostController(ComentarioRepository comentarioRepository, PostRepository postRepository, CurtidaRepository curtidaRepository, UsuarioRepository usuarioRepository) {
        this.comentarioRepository = comentarioRepository;
        this.postRepository = postRepository;
        this.curtidaRepository = curtidaRepository;
        this.usuarioRepository = usuarioRepository;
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
    public PostResponseDTO adicionarPost(@RequestBody PostRequestDTO request) {
        Post novo = new Post();

        novo.setDataCriacao(LocalDate.now());
        novo.setConteudo(request.getConteudo());
        novo.setUsuario(usuarioRepository.findById(request.getIdUsuario()).get());

        this.postRepository.save(novo);

        return new PostResponseDTO(novo);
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
