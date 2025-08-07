package com.prova.springboot.controllers;
import com.prova.springboot.dtos.Usuario.UsuarioRequestDTO;
import com.prova.springboot.dtos.Usuario.UsuarioResponseDTO;
import com.prova.springboot.entities.Post;
import com.prova.springboot.entities.Usuario;
import com.prova.springboot.repository.PostRepository;
import com.prova.springboot.repository.UsuarioRepository;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioRepository usuarioRepository;
    private final PostRepository postRepository;

    public UsuarioController(UsuarioRepository usuarioRepository, PostRepository postRepository) {
        this.usuarioRepository = usuarioRepository;
        this.postRepository = postRepository;
    }

    @GetMapping
    public List<Usuario> listar() {
        return this.usuarioRepository.findAll();
    }

    @GetMapping("/{idUsuario}")
    public Usuario buscarUsuario(@PathVariable Integer idUsuario) {
        return this.usuarioRepository.findById(idUsuario).get();
    }

    @PostMapping
    public UsuarioResponseDTO adicionarUsuario(@RequestBody UsuarioRequestDTO request) {
        Usuario novo = new Usuario();
        novo.setDataCadastro(LocalDate.now());
        novo.setNome(request.getNome());
        novo.setEmail(request.getEmail());

        this.usuarioRepository.save(novo);

        return new UsuarioResponseDTO(novo);
    }

    @PutMapping("/{idUsuario}")
    public Usuario alterarUsuario(
            @PathVariable Integer idUsuario,
            @RequestBody Usuario usuario
    ) {
        Usuario alterar = this.usuarioRepository.findById(idUsuario).get();

        alterar.setNome(usuario.getNome());
        alterar.setEmail(usuario.getEmail());

        this.usuarioRepository.save(alterar);

        return alterar;
    }

    @DeleteMapping("/{idUsuario}")
    public Usuario removerUsuario(@PathVariable Integer idUsuario) {
        Usuario usuario = this.usuarioRepository.findById(idUsuario).get();

        this.usuarioRepository.deleteById(idUsuario);

        return usuario;
    }

    @GetMapping("/{idUsuario}/posts")
    public List<Post> listarPosts(@PathVariable Integer idUsuario) {
        return postRepository.findByUsuarioId(idUsuario); // Lista as postagens do usuario
    }
}
