package br.com.senac.estoque.service;
import br.com.senac.estoque.model.Produto; import br.com.senac.estoque.repository.ProdutoRepository; import java.util.*;
public class EstoqueService {
 private final ProdutoRepository repository;
 public EstoqueService(ProdutoRepository repository){this.repository=Objects.requireNonNull(repository);}
 public void cadastrar(Produto produto){if(repository.buscarPorId(produto.getId()).isPresent())throw new IllegalArgumentException("ID já cadastrado");repository.salvar(produto);}
 public List<Produto> listar(){return repository.listar();}
 public void repor(Long id,int quantidade){Produto p=repository.buscarPorId(id).orElseThrow(()->new NoSuchElementException("Produto não encontrado"));p.adicionarEstoque(quantidade);repository.salvar(p);}
}
