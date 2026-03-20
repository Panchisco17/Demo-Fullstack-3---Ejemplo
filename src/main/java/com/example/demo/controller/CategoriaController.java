package com.example.demo.controller;

import com.example.demo.model.Categoria;
import com.example.demo.repository.CategoriaInterface;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/categoria/")
public class CategoriaController {

    private final CategoriaInterface categoriaInterface;

    public CategoriaController(CategoriaInterface categoriaInterface) {
        this.categoriaInterface = categoriaInterface;
    }

    @GetMapping("listar/")
    public ResponseEntity<?> listarCategorias(){
        return ResponseEntity.ok(categoriaInterface.findAll());
    }

    @GetMapping("listar/{id_categoria}")
    public ResponseEntity<?> listarCategoriasByID(@PathVariable Integer id_categoria){
        return ResponseEntity.ok(categoriaInterface.findById(id_categoria));
    }

    @PostMapping("addCategoria")
    public ResponseEntity<?> addCategoria(@RequestBody Categoria categoria){

        if (categoria == null || categoria.getId() == null || categoria.getNombre() == null){
            return ResponseEntity.badRequest()
                    .body(Map.of("Mensaje:", "Debes ingresar todas las variables"));
        }

        Categoria categoriaCreada = categoriaInterface.save(categoria);

        return ResponseEntity.status(HttpStatus.CREATED).body(categoriaCreada);
    }
}
