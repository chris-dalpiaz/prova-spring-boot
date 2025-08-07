package com.prova.springboot.controllers;

import com.prova.springboot.dtos.curtida.CurtidaRequestDTO;
import com.prova.springboot.dtos.curtida.CurtidaResponseDTO;
import com.prova.springboot.entities.Curtida;
import com.prova.springboot.repository.CurtidaRepository;
import com.prova.springboot.repository.PostRepository;
import com.prova.springboot.repository.UsuarioRepository;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/curtidas")
public class CurtidaController {

    private final UsuarioRepository usuarioRepository;
    private final PostRepository postRepository;
    private final CurtidaRepository curtidaRepository;

    public CurtidaController(UsuarioRepository usuarioRepository, PostRepository postRepository, CurtidaRepository curtidaRepository) {
        this.usuarioRepository = usuarioRepository;
        this.postRepository = postRepository;
        this.curtidaRepository = curtidaRepository;
    }

    @PostMapping
    public CurtidaResponseDTO adicionarCurtida(@RequestBody CurtidaRequestDTO request) {
        Curtida novo = new Curtida();

        novo.setUsuario(usuarioRepository.findById(request.getIdUsuario()).orElseThrow());
        novo.setPost(postRepository.findById(request.getIdPost()).orElseThrow());

        this.curtidaRepository.save(novo);
        return new CurtidaResponseDTO(novo);
    }
}
