package com.adas.crud_produtos.service;

import com.adas.crud_produtos.model.ProdutoModel;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Service
public class ProdutosService {
    List<ProdutoModel> listaProdutos = new ArrayList<>();

    Random random = new Random();
    long qualquerLong = random.nextLong();

    //listar os produtos
    public List<ProdutoModel> listAll() {
        return this.listaProdutos;
    }

    //cadastrar produto
    public ProdutoModel addProduct(String nome, double preco, String categoria) {
        ProdutoModel novoProduto = new ProdutoModel();

        novoProduto.setNome(nome);
        novoProduto.setPreco(preco);
        novoProduto.setCategoria(categoria);
        novoProduto.setAtivo(true);
        novoProduto.setId(qualquerLong);

        listaProdutos.add(novoProduto);

        return novoProduto;
    }
}
