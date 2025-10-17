package com.generation.pegasusgame.controller;
import com.generation.pegasusgame.model.Produto;
import com.generation.pegasusgame.repository.ProdutoRepository;
import com.generation.pegasusgame.repository.CategoriaRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/produtos")
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class ProdutoController {

    @Autowired
    private ProdutoRepository produtoRepository;

    @Autowired
    private CategoriaRepository categoriaRepository;

    // GET all
    @GetMapping
    public ResponseEntity<List<Produto>> getAll() {
        return ResponseEntity.ok(produtoRepository.findAll());
    }

    // GET by Id
    @GetMapping("/{id}")
    public ResponseEntity<Produto> getById(@PathVariable Long id) {
        Optional<Produto> produto = produtoRepository.findById(id);

        return produto.map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    // GET by Nome
    @GetMapping("/nome/{nome}")
    public ResponseEntity<List<Produto>> getByNome(@PathVariable String nome) {
        return ResponseEntity.ok(produtoRepository.findAllByNomeContainingIgnoreCase(nome));
    }

    // GET by Preço (faixa)
    @GetMapping("/preco")
    public ResponseEntity<List<Produto>> getByPrecoBetween(@RequestParam BigDecimal min, @RequestParam BigDecimal max) {
        return ResponseEntity.ok(produtoRepository.findAllByPrecoBetween(min, max));
    }

    // POST
    @PostMapping
    public ResponseEntity<Produto> post(@Valid @RequestBody Produto produto) {
        if (produto.getCategoria() == null || produto.getCategoria().getId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Categoria é obrigatória");
        }

        if (!categoriaRepository.existsById(produto.getCategoria().getId())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Categoria não encontrada");
        }

        return ResponseEntity.status(HttpStatus.CREATED).body(produtoRepository.save(produto));
    }

    // PUT
    @PutMapping
    public ResponseEntity<Produto> put(@Valid @RequestBody Produto produto) {
        Optional<Produto> existente = produtoRepository.findById(produto.getId());

        if (existente.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        if (produto.getCategoria() == null || produto.getCategoria().getId() == null ||
                !categoriaRepository.existsById(produto.getCategoria().getId())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Categoria inválida");
        }

        return ResponseEntity.ok(produtoRepository.save(produto));
    }

    // DELETE
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        Optional<Produto> produto = produtoRepository.findById(id);

        if (produto.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }

        produtoRepository.deleteById(id);
    }
    
 // Produtos com preço maior que X (ordem crescente)
    @GetMapping("/preco/maior/{valor}")
    public ResponseEntity<List<Produto>> getByPrecoMaior(@PathVariable BigDecimal valor) {
        return ResponseEntity.ok(produtoRepository.findAllByPrecoGreaterThanOrderByPrecoAsc(valor));
    }

    // Produtos com preço menor que X (ordem decrescente)
    @GetMapping("/preco/menor/{valor}")
    public ResponseEntity<List<Produto>> getByPrecoMenor(@PathVariable BigDecimal valor) {
        return ResponseEntity.ok(produtoRepository.findAllByPrecoLessThanOrderByPrecoDesc(valor));
    }
}

