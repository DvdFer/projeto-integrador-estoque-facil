package br.com.senac.estoque.repository;
import br.com.senac.estoque.model.Produto; import java.util.*;
public interface ProdutoRepository { void salvar(Produto produto); Optional<Produto> buscarPorId(Long id); List<Produto> listar(); }
