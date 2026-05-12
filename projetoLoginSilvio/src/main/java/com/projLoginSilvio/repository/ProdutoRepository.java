package com.projLoginSilvio.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projLoginSilvio.entity.ProdutoEntity;

public interface ProdutoRepository extends JpaRepository<ProdutoEntity, Long>{
}