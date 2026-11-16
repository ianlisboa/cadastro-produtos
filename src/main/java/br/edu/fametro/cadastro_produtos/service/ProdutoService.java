package br.edu.fametro.cadastro_produtos.service;

import br.edu.fametro.cadastro_produtos.dto.ProdutoRequestDTO;
import br.edu.fametro.cadastro_produtos.dto.ProdutoResponseDTO;
import br.edu.fametro.cadastro_produtos.exception.ProdutoNaoEncontradoException;
import br.edu.fametro.cadastro_produtos.model.Produto;
import br.edu.fametro.cadastro_produtos.repository.ProdutoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProdutoService {

    private final ProdutoRepository repository;

    public ProdutoResponseDTO cadastrar(ProdutoRequestDTO dto) {
        Produto produto = new Produto();
        copiarDados(dto, produto);
        return new ProdutoResponseDTO(repository.save(produto));
    }

    public List<ProdutoResponseDTO> listar() {
        return repository.findAll().stream().map(ProdutoResponseDTO::new).toList();
    }

    public ProdutoResponseDTO buscarPorId(Long id) {
        return new ProdutoResponseDTO(buscarEntidade(id));
    }

    public ProdutoResponseDTO atualizar(Long id, ProdutoRequestDTO dto) {
        Produto produto = buscarEntidade(id);
        copiarDados(dto, produto);
        return new ProdutoResponseDTO(repository.save(produto));
    }

    public void excluir(Long id) {
        repository.delete(buscarEntidade(id));
    }

    private Produto buscarEntidade(Long id) {
        return repository.findById(id).orElseThrow(() -> new ProdutoNaoEncontradoException(id));
    }

    private void copiarDados(ProdutoRequestDTO dto, Produto produto) {
        produto.setNome(dto.nome());
        produto.setCategoria(dto.categoria());
        produto.setPrecoUnitario(dto.precoUnitario());
        produto.setQuantidadeEstoque(dto.quantidadeEstoque());
    }
}