package io.springProject.produtosProjeto.controller;

import io.springProject.produtosProjeto.model.Produto;
import io.springProject.produtosProjeto.repository.ProdutoRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;


@RestController
@RequestMapping("produtos")
public class ProdutoController {

    @PostMapping
    public Produto salvar(@RequestBody Produto produto){
        produtoRepository.save(produto);
        System.out.println("Produto salvo "+produto);
        return produto;
    }

    private ProdutoRepository produtoRepository;

    public ProdutoController(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    @GetMapping("/{id}")
    public Produto obterPorId(@PathVariable("id") Long id){
        return produtoRepository.findById(id).orElse(null);
    }

    @DeleteMapping("/{id}")
    public void deletarPorId(@PathVariable("id") Long id){
        produtoRepository.deleteById(id);
    }

    @PutMapping("/{id}")
    public void atualizarProduto(@PathVariable("id") Long id, @RequestBody Produto produto){
        produto.setId(id);
        produtoRepository.save(produto);
    }

    @GetMapping
    public List<Produto> buscarPorNome(@RequestParam("nome") String nome){
        return produtoRepository.findByNome(nome);
    }
}
