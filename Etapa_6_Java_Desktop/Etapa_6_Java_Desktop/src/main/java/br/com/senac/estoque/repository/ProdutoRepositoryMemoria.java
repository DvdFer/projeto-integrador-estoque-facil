package br.com.senac.estoque.repository;
import br.com.senac.estoque.model.Produto; import java.util.*;
public class ProdutoRepositoryMemoria implements ProdutoRepository {
 private final Map<Long,Produto> dados=new LinkedHashMap<>();
 public void salvar(Produto p){dados.put(p.getId(),p);}
 public Optional<Produto> buscarPorId(Long id){return Optional.ofNullable(dados.get(id));}
 public List<Produto> listar(){return new ArrayList<>(dados.values());}
}
