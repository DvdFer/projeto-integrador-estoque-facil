package br.com.senac.estoque.model;
import jakarta.persistence.*; import jakarta.validation.constraints.*; import java.math.BigDecimal;
@Entity @Table(name="produtos")
public class Produto {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @NotBlank @Size(max=80) private String nome;
 @NotNull @DecimalMin("0.01") @Column(precision=12,scale=2) private BigDecimal preco;
 @Min(0) private int quantidade;
 protected Produto(){}
 public Produto(String nome,BigDecimal preco,int quantidade){this.nome=nome;this.preco=preco;this.quantidade=quantidade;}
 public Long getId(){return id;} public String getNome(){return nome;} public BigDecimal getPreco(){return preco;} public int getQuantidade(){return quantidade;}
 public void setNome(String nome){this.nome=nome;} public void setPreco(BigDecimal preco){this.preco=preco;} public void setQuantidade(int quantidade){this.quantidade=quantidade;}
}
