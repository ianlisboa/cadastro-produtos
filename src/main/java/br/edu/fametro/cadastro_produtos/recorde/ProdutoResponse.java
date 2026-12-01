package br.edu.fametro.cadastro_produtos.recorde;

import br.edu.fametro.cadastro_produtos.model.Produto;

public record ProdutoResponse(
        Long id,
        String nome,
        String categoria,
        float precoUnitario,
        Integer quantidadeEstoque
) {
    public ProdutoResponse(Produto p) {
        this(p.getId(), p.getNome(), p.getCategoria(), p.getPrecoUnitario(), p.getQuantidadeEstoque());
    }
}