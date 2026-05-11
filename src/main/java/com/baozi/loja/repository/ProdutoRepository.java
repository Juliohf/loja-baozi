package com.baozi.loja.repository;

import com.baozi.loja.model.Produto;
import com.baozi.loja.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}