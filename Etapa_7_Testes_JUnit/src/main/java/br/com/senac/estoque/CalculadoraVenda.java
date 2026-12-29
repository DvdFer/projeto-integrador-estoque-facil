package br.com.senac.estoque;
import java.math.BigDecimal; import java.math.RoundingMode;
public class CalculadoraVenda {
 public BigDecimal calcularTotal(BigDecimal preco,int quantidade){
  if(preco==null||preco.signum()<0||quantidade<=0)throw new IllegalArgumentException("Entrada inválida");
  return preco.multiply(BigDecimal.valueOf(quantidade)).setScale(2,RoundingMode.HALF_UP);
 }
}
