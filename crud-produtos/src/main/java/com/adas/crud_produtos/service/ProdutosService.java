package com.adas.crud_produtos.service;

import com.adas.crud_produtos.model.ProdutoModel;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProdutosService {
    List<ProdutoModel> listaProdutos = new ArrayList<>();

    public List<ProdutoModel> listAll() {
        return this.listaProdutos;
    }
}
