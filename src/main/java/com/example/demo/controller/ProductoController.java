package com.example.demo.controller;

import com.example.demo.model.Categoria;
import com.example.demo.model.Producto;
import com.example.demo.repository.CategoriaInterface;
import com.example.demo.repository.ProductoInterface;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/")
public class ProductoController {

    private final CategoriaInterface categoriaInterface;

    private final ProductoInterface productoInterface;

    public ProductoController(CategoriaInterface categoriaInterface, ProductoInterface productoInterface) {
        this.categoriaInterface = categoriaInterface;
        this.productoInterface = productoInterface;
    }

    @GetMapping("listarProductos")
    public ResponseEntity<?> listarProductos(){

        return ResponseEntity.ok(productoInterface.findAll());
    }

    @PostMapping("addProducto")
    public ResponseEntity<?> addProducto(@RequestBody Producto nuevoProducto){
        nuevoProducto.setCategoria(categoriaInterface.getReferenceById(nuevoProducto.getID_categoria()));
        Producto prodSave = productoInterface.save(nuevoProducto);
        return ResponseEntity.status(HttpStatus.CREATED).body(prodSave);

    }

    /*@PostMapping("addProducto")
    public ResponseEntity<?> addProducto2(@RequestBody Producto nuevoProducto){
        Integer id_categoria = nuevoProducto.getCategoria().getId();
        Categoria categoria = categoriaInterface.getReferenceById(id_categoria);

        nuevoProducto.setCategoria(categoria);

        Producto prodSave = productoInterface.save(nuevoProducto);

        return ResponseEntity.status(HttpStatus.CREATED).body(prodSave);

    }*/
}
