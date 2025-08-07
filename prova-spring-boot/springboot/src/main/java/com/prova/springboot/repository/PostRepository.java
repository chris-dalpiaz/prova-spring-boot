package com.prova.springboot.repository;

import com.prova.springboot.entities.Post;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PostRepository extends JpaRepository<Post, Integer> {
    List<Post> findByUsuarioId(Integer idUsuario);
}
