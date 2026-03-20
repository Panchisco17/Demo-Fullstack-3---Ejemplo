package com.example.demo.repository;

import com.example.demo.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaInterface extends JpaRepository<Categoria, Integer> {
}
