package br.com.senac.estoque.service;
import br.com.senac.estoque.dto.ProdutoRequest; import br.com.senac.estoque.model.Produto; import br.com.senac.estoque.repository.ProdutoRepository;
import org.springframework.stereotype.Service; import java.util.*;
@Service public class ProdutoService {
 private final ProdutoRepository repository;
 public ProdutoService(ProdutoRepository repository){this.repository=repository;}
 public List<Produto> listar(){return repository.findAll();}
 public Produto buscar(Long id){return repository.findById(id).orElseThrow(()->new NoSuchElementException("Produto não encontrado: "+id));}
 public Produto criar(ProdutoRequest r){return repository.save(new Produto(r.nome().trim(),r.preco(),r.quantidade()));}
 public Produto atualizar(Long id,ProdutoRequest r){Produto p=buscar(id);p.setNome(r.nome().trim());p.setPreco(r.preco());p.setQuantidade(r.quantidade());return repository.save(p);}
 public void excluir(Long id){repository.delete(buscar(id));}
}
