package br.edu.fametro.cadastro_produtos.repository;

import br.edu.fametro.cadastro_produtos.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}