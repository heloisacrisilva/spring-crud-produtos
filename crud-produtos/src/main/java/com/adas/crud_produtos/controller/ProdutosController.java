package com.adas.crud_produtos.controller;

import com.adas.crud_produtos.model.Produto;
import com.adas.crud_produtos.service.ProdutosService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/produtos")
public class ProdutosController {

    private final ProdutosService produtosService;

    public ProdutosController(ProdutosService produtosService) {
        this.produtosService = produtosService;
    }

    @GetMapping
    public List<Produto> listAll () {
        return this.produtosService.listAll();
    }

    @PostMapping("/novo")
    public Produto addProduct(@RequestBody Produto dados ) {
        return this.produtosService.addProduct(dados.getNome(), dados.getPreco(), dados.getCategoria());
    }

    @GetMapping("/quantidade")
    public Integer lenProducts() {
        return this.produtosService.lenProducts();
    }

    @GetMapping("/{id}")
    public Produto findOne(@PathVariable Long id ) {
        return this.produtosService.findOne(id);
    }

    @PutMapping("/{id}")
    public Produto updateProduct(@PathVariable Long id, @RequestBody Produto dados ) {
        return this.produtosService.updateProduct(id, dados.getNome(), dados.getPreco(), dados.getCategoria());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable Long id ) {
        return this.produtosService.deleteProduct(id);
    }

}
