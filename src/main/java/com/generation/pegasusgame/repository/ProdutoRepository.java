package com.generation.pegasusgame.repository;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.generation.pegasusgame.model.Produto;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long> {

    List<Produto> findAllByNomeContainingIgnoreCase(String nome);

    List<Produto> findAllByPrecoBetween(BigDecimal min, BigDecimal max);

//Busca todos os produtos com preço maior que X em ordem crescente
List<Produto> findAllByPrecoGreaterThanOrderByPrecoAsc(BigDecimal preco);

//Busca todos os produtos com preço menor que X em ordem decrescente
List<Produto> findAllByPrecoLessThanOrderByPrecoDesc(BigDecimal preco);
}
