package com.generation.pegasusgame.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "tb_produtos")
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O nome é obrigatório")
    @Size(min = 2, max = 255, message = "O nome deve ter entre 2 e 255 caracteres")
    private String nome;

    @NotBlank(message = "O tipo é obrigatório")
    private String tipo; // pode repetir a categoria (rpg, aventura, etc.)

    @NotNull(message = "O preço é obrigatório")
    @DecimalMin(value = "0.00", inclusive = true, message = "O preço não pode ser negativo")
    @Digits(integer = 8, fraction = 2)
    private BigDecimal preco;

    @Size(max = 500, message = "A URL da imagem deve ter no máximo 500 caracteres")
    private String imagem;

    @Column(name = "data_lancamento")
    private LocalDate dataLancamento;

    @ManyToOne
    @JoinColumn(name = "categoria_id")
    @JsonIgnoreProperties("produtos")
    @NotNull(message = "A categoria é obrigatória")
    private Categoria categoria;

    // Getters e Setters
    public Long getId() { 
        return id; 
    }
    public void setId(Long id) { 
        this.id = id; 
    }

    public String getNome() { 
        return nome; 
    }
    public void setNome(String nome) { 
        this.nome = nome; 
    }

    public String getTipo() { 
        return tipo; 
    }
    public void setTipo(String tipo) { 
        this.tipo = tipo; 
    }

    public BigDecimal getPreco() { 
        return preco; 
    }
    public void setPreco(BigDecimal preco) { 
        this.preco = preco; 
    }

    public String getImagem() { 
        return imagem; 
    }
    public void setImagem(String imagem) { 
        this.imagem = imagem; 
    }

    public LocalDate getDataLancamento() { 
        return dataLancamento; 
    }
    public void setDataLancamento(LocalDate dataLancamento) { 
        this.dataLancamento = dataLancamento; 
    }

    public Categoria getCategoria() { 
        return categoria; 
    }
    public void setCategoria(Categoria categoria) { 
        this.categoria = categoria; 
    }
}
