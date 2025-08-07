package com.prova.springboot.repository;

import com.prova.springboot.entities.Comentario;
import com.prova.springboot.entities.Curtida;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CurtidaRepository extends JpaRepository<Curtida, Integer> {
    List<Curtida> findByPostId(Integer idPost);
}
