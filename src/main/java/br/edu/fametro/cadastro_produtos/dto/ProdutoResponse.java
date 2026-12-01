package br.edu.fametro.cadastro_produtos.dto;

import br.edu.fametro.cadastro_produtos.model.Produto;
import java.math.BigDecimal;

public record ProdutoResponseDTO(
        Long id,
        String nome,
        String categoria,
        BigDecimal precoUnitario,
        Integer quantidadeEstoque
) {
    public ProdutoResponseDTO(Produto p) {
        this(p.getId(), p.getNome(), p.getCategoria(), p.getPrecoUnitario(), p.getQuantidadeEstoque());
    }
}
