package io.springProject.produtosProjeto.repository;

import io.springProject.produtosProjeto.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ProdutoRepository extends JpaRepository<Produto, Long>{

    Optional<Produto> findById(Long id);
    List<Produto> findByNome(String nome);
}
