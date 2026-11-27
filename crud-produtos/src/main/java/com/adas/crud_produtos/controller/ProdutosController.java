package com.adas.crud_produtos.controller;

import com.adas.crud_produtos.model.ProdutoModel;
import com.adas.crud_produtos.service.ProdutosService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
}
