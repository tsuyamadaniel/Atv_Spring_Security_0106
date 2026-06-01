package com.tsuyama.demo.models;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity // serve para criar uma entidade
@Table(name = "TB_PRODUTO") // serve para nomear o banco de dados utilizado
public class ProdutoModel {

    @Id // serve para atribuir um ID, a chave primária do banco
    @GeneratedValue(strategy = GenerationType.IDENTITY) // serve para que o banco utilize  a auto-incrementação
    private Long id;
    private String nome;
    @Column(name = "preco_do_produto") // força a coluna do banco utilizar o nome atribuído aqui
    private BigDecimal preco;
    @Column(name = "quant_estoque") // força a coluna do banco utilizar o nome atribuído aqui
    private Integer estoque;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BigDecimal getPreco() { return preco; }

    public void setPreco(BigDecimal preco) { this.preco = preco; }

    public String getNome() { return nome; }

    public void setNome(String nome) { this.nome = nome; }

    public Integer getEstoque() { return estoque; }

    public void setEstoque(Integer estoque) { this.estoque = estoque; }
}
