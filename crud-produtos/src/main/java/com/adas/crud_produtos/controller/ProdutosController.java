package com.adas.crud_produtos.controller;

import com.adas.crud_produtos.model.ProdutoModel;
import com.adas.crud_produtos.service.ProdutosService;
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
    public List<ProdutoModel> listAll () {
        return this.produtosService.listAll();
    }

    @PostMapping("/novo")
    public ProdutoModel addProduct(@RequestBody ProdutoModel dados ) {
        return this.produtosService.addProduct(dados.getNome(), dados.getPreco(), dados.getCategoria());
    }
}
