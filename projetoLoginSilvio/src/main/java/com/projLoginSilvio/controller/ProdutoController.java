package com.projLoginSilvio.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.projLoginSilvio.entity.ProdutoEntity;
import com.projLoginSilvio.service.ProdutoService;

@RestController
@RequestMapping("/produto")
public class ProdutoController {

	private final ProdutoService prodService;

	public ProdutoController(ProdutoService prodService) {
		this.prodService = prodService;
	}

	@GetMapping("/{id}")
	public ResponseEntity<ProdutoEntity> getProdutoById(@PathVariable Long id) {
		ProdutoEntity produto = prodService.getProdutoById(id);
		if (produto != null) {
			return ResponseEntity.ok(produto);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@GetMapping("/")
	public ResponseEntity<List<ProdutoEntity>> getAllProduto() {
		List<ProdutoEntity> produto = prodService.getAllProduto();
		return ResponseEntity.ok(produto);
	}

	@PostMapping("/")
	public ResponseEntity<ProdutoEntity> saveProduto(@RequestBody ProdutoEntity produto) {
		ProdutoEntity saveProduto = prodService.saveProduto(produto);
		return ResponseEntity.status(HttpStatus.CREATED).body(saveProduto);
	}

	@PutMapping("/{id}")
	public ResponseEntity<ProdutoEntity> updateProduto(@PathVariable Long id, @RequestBody ProdutoEntity produto) {
		ProdutoEntity updateProduto = prodService.updateProduto(id, produto);
		if (updateProduto != null) {
			return ResponseEntity.ok(updateProduto);
		} else {
			return ResponseEntity.notFound().build();
		}
	}
}
