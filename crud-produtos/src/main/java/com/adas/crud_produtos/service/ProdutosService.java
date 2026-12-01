package com.adas.crud_produtos.service;

import com.adas.crud_produtos.model.Produto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class ProdutosService {
    private final List<Produto> listaProdutos = new ArrayList<>();

   private  final AtomicLong contadorId = new AtomicLong(0);

    //listar os produtos
    public List<Produto> listAll() {
        return this.listaProdutos;
    }

    //cadastrar produto
    public Produto addProduct(String nome, double preco, String categoria) {

        for (int i = 0; i < this.listaProdutos.size(); i++) {
            Produto produtoAtual = listaProdutos.get(i);

            if (produtoAtual.getNome().equals(nome)) {
                throw new ResponseStatusException(HttpStatus.CONFLICT, "Já possui um produto cadastrado com este nome.");
            }
        }

        Produto novoProduto = new Produto();

        novoProduto.setId(contadorId.incrementAndGet());
        novoProduto.setNome(nome);
        novoProduto.setPreco(preco);
        novoProduto.setCategoria(categoria);
        novoProduto.setAtivo(true);

        listaProdutos.add(novoProduto);

        return novoProduto;
    }

    // exibir um produto
    public Produto findOne(Long id) {
        for (int i = 0; i < this.listaProdutos.size(); i++) {
            Produto produtoAtual = listaProdutos.get(i);

            if (produtoAtual.getId().equals(id)) {
                return produtoAtual;
            }
        }
        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Produto não encontrado.");
    }

    // atualizar produto
    public Produto updateProduct(Long id, String novoNome, double novoPreco, String novaCategoria) {
        for (int i = 0; i < this.listaProdutos.size(); i++) {
            Produto produtoAtual = listaProdutos.get(i);

            if (produtoAtual.getId().equals(id)) {
                produtoAtual.setNome(novoNome);
                produtoAtual.setPreco(novoPreco);
                produtoAtual.setCategoria(novaCategoria);

                return produtoAtual;
            }
        }
        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Produto não encontrado.");
    }

    //deletar produto
    public ResponseEntity<String> deleteProduct(Long id) {
        for (int i = 0; i < this.listaProdutos.size(); i++) {
            Produto produtoAtual = listaProdutos.get(i);

            if (produtoAtual.getId().equals(id)) {
                listaProdutos.remove(i);
                return ResponseEntity.ok("Produto excluído com sucesso: " + produtoAtual.getNome());
            }
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Produto não encontrado.");
    }

    //retornar quantidade de protudos na lista
    public Integer lenProducts() {
        return this.listaProdutos.size();
    }
}
