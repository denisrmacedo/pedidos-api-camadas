package com.denis.pedidos.api.repository;

import com.denis.pedidos.api.domain.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}