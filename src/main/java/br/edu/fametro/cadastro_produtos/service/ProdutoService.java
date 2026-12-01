package br.edu.fametro.cadastro_produtos.service;

import br.edu.fametro.cadastro_produtos.recorde.ProdutoRequest;
import br.edu.fametro.cadastro_produtos.recorde.ProdutoResponse;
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

    public ProdutoResponse cadastrar(ProdutoRequest request) {
        Produto produto = new Produto();
        copiarDados(request, produto);
        return new ProdutoResponse(repository.save(produto));
    }

    public List<ProdutoResponse> listar() {
        return repository.findAll().stream().map(ProdutoResponse::new).toList();
    }

    public ProdutoResponse buscarPorId(Long id) {
        return new ProdutoResponse(buscarEntidade(id));
    }

    public ProdutoResponse atualizar(Long id, ProdutoRequest request) {
        Produto produto = buscarEntidade(id);
        copiarDados(request, produto);
        return new ProdutoResponse(repository.save(produto));
    }

    public void excluir(Long id) {
        repository.delete(buscarEntidade(id));
    }

    private Produto buscarEntidade(Long id) {
        return repository.findById(id).orElseThrow(() -> new ProdutoNaoEncontradoException(id));
    }

    private void copiarDados(ProdutoRequest request, Produto produto) {
        produto.setNome(request.nome());
        produto.setCategoria(request.categoria());
        produto.setPrecoUnitario(request.precoUnitario());
        produto.setQuantidadeEstoque(request.quantidadeEstoque());
    }
}