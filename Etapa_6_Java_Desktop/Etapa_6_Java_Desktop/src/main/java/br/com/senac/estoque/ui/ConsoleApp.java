package br.com.senac.estoque.ui;
import br.com.senac.estoque.model.Produto; import br.com.senac.estoque.repository.*; import br.com.senac.estoque.service.*; import java.math.BigDecimal;
public class ConsoleApp {
 public static void main(String[] args){
  ProdutoRepository repo=new ProdutoRepositoryMemoria(); EstoqueService estoque=new EstoqueService(repo);
  estoque.cadastrar(new Produto(1L,"Teclado USB",new BigDecimal("89.90"),10));
  System.out.println("Produtos cadastrados: "+estoque.listar().size());
  estoque.repor(1L,5);
  System.out.println("Estoque após reposição: "+estoque.listar().get(0).getQuantidade());
  BigDecimal total=new CalculadoraVenda().calcularTotal(new BigDecimal("89.90"),2);
  System.out.println("Total de duas unidades: R$ "+total);
 }
}
