package com.denis.pedidos.api.domain;

import com.denis.pedidos.api.exception.RegraNegocioException;
import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "produto")
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 120)
    private String nome;

    @Column(length =500)
    private String descricao;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal preco;

    @Column(nullable = false)
    private Integer estoque;

    @Column(nullable = false)
    private boolean ativo;

    protected Produto() {}

    public Produto(String nome, String descricao, BigDecimal preco, Integer estoque){
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
        this.estoque = estoque;
    }

    public void atualizar(String nome, String descricao, BigDecimal preco, Integer estoque){
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
        this.estoque = estoque;
    }

    public void baixarEstoque(int quantidade){
        validarQuantidade(quantidade);
        if (quantidade > this.estoque){
            throw new RegraNegocioException("Estoque insuficiente para o produto " + nome);
        }
        this.estoque -= quantidade;
    }

    public void devolverEstoque(int quantidade){
        validarQuantidade(quantidade);
        this.estoque += quantidade;
    }

    public void validarQuantidade(int quantidade){
        if (quantidade <= 0){
            throw new RegraNegocioException("A quantidade deve ser maior que zero");
        }
    }

    public void desativar(){
        this.ativo = false;
    }

    public Long getId(){
        return id;
    }

    public String getNome(){
        return nome;
    }

    public String getDescricao(){
        return descricao;
    }

    public BigDecimal getPreco(){
        return preco;
    }

    public boolean isAtivo(){
        return ativo;
    }
}
