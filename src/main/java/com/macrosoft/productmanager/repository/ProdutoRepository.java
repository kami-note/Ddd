package com.macrosoft.productmanager.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.macrosoft.productmanager.model.Produto;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}

