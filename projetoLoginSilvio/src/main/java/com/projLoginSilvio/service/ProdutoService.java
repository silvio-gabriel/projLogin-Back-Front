package com.projLoginSilvio.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.projLoginSilvio.entity.ProdutoEntity;
import com.projLoginSilvio.repository.ProdutoRepository;

@Service
public class ProdutoService {

	private final ProdutoRepository prodRepository;

	public ProdutoService(ProdutoRepository prodRepository) {
		this.prodRepository = prodRepository;
	}

	public List<ProdutoEntity> getAllProduto() {
		return prodRepository.findAll();
	}

	public ProdutoEntity getProdutoById(Long id) {
		Optional<ProdutoEntity> produto = prodRepository.findById(id);
		return produto.orElse(null);
	}

	public ProdutoEntity saveProduto(ProdutoEntity produto) {
		return prodRepository.save(produto);
	}

	public ProdutoEntity updateProduto(Long id, ProdutoEntity alterarProd) {
		Optional<ProdutoEntity> existeProd = prodRepository.findById(id);
		if (existeProd.isPresent()) {
			alterarProd.setId(id);
			return prodRepository.save(alterarProd);
		}
		return null;
	}

	public boolean deleteProduto(Long id) {
		Optional<ProdutoEntity> existeProd = prodRepository.findById(id);
		if (existeProd.isPresent()) {
			prodRepository.deleteById(id);
			return true;
		}
		return false;
	}
}