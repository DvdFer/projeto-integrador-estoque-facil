package br.com.senac.estoque.model;
import java.math.BigDecimal;
public class Produto {
 private Long id; private String nome; private BigDecimal preco; private int quantidade;
 public Produto(Long id,String nome,BigDecimal preco,int quantidade){
  if(nome==null||nome.isBlank()) throw new IllegalArgumentException("Nome obrigatório");
  if(preco==null||preco.signum()<0) throw new IllegalArgumentException("Preço inválido");
  if(quantidade<0) throw new IllegalArgumentException("Quantidade inválida");
  this.id=id;this.nome=nome;this.preco=preco;this.quantidade=quantidade;
 }
 public Long getId(){return id;} public String getNome(){return nome;} public BigDecimal getPreco(){return preco;} public int getQuantidade(){return quantidade;}
 public void adicionarEstoque(int qtd){if(qtd<=0)throw new IllegalArgumentException("Quantidade deve ser positiva");quantidade+=qtd;}
 public void baixarEstoque(int qtd){if(qtd<=0||qtd>quantidade)throw new IllegalArgumentException("Estoque insuficiente ou quantidade inválida");quantidade-=qtd;}
}
