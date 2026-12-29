package br.com.senac.estoque.dto;
import jakarta.validation.constraints.*; import java.math.BigDecimal;
public record ProdutoRequest(@NotBlank @Size(max=80) String nome,@NotNull @DecimalMin("0.01") BigDecimal preco,@Min(0) int quantidade) {}
