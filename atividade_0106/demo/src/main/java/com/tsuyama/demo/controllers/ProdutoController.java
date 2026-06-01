package com.tsuyama.demo.controllers;

import com.tsuyama.demo.models.ProdutoModel;
import com.tsuyama.demo.services.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController // serve para a classe responder as requisições web em formato JSON
@RequestMapping(path = {"/produtos"}) // Define o endereço padrão da API (ex: localhost:8080/produtos)
public class ProdutoController {

    @Autowired // injeção de dependência, criação do service pelo Spring
    private ProdutoService produtoService;

    @GetMapping // serve para mapear as requisições HTTP do tipo GET, utilizado para busca. Ex: buscar todos os produtos
        public ResponseEntity<List<ProdutoModel> > buscarTodosOsProdutos(){
          List<ProdutoModel> requeste = produtoService.buscarTodosProdutos();
        return ResponseEntity.ok().body(requeste);
    }

    @PostMapping // mapeia requisições HTTP do tipo POST, utilizado para criar. Ex: criar produtos
    public ResponseEntity <ProdutoModel> criarProdutos(@RequestBody ProdutoModel produtoModel){
        ProdutoModel requeste = produtoService.criarProduto(produtoModel);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequestUri()
                .path("/{id}").buildAndExpand(produtoModel.getId())
                .toUri();
        return  ResponseEntity.created(uri).body(requeste);
    }

    @DeleteMapping("/{id}") // mapeia requisições HTTP do tipo DELETE para EXCLUIR baseado no ID da URL
    public ResponseEntity<?> deletarProdutos(@PathVariable Long id){
        produtoService.deletarProduto(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}") // mapeia requisições HTTP do tipo GET para BUSCAR apenas um produto por ID
    public Optional<ProdutoModel> buscarProdutoPorId(@PathVariable Long id){
        return  produtoService.buscarProdutoId(id);
    }

    @PutMapping("/{id}") // mapeia requisições HTTP do tipo PUT para ATUALIZAR um produto baseado no ID da URL
    public ResponseEntity <ProdutoModel> atualizarProdutos(@PathVariable Long id, @RequestBody ProdutoModel ProdutoModel){
        ProdutoModel requeste = produtoService.atualizarProduto(id, ProdutoModel);
        return  ResponseEntity.ok().body(requeste);

    }



}
