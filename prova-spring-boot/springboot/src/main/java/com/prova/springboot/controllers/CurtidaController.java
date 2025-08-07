package com.prova.springboot.controllers;

import com.prova.springboot.entities.Curtida;
import com.prova.springboot.repository.CurtidaRepository;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/curtidas")
public class CurtidaController {

    private final CurtidaRepository curtidaRepository;

    public CurtidaController(CurtidaRepository curtidaRepository) {
        this.curtidaRepository = curtidaRepository;
    }

    @PostMapping
    public Curtida adicionarCurtida(@RequestBody Curtida curtida) {
        this.curtidaRepository.save(curtida);
        return curtida;
    }
}
