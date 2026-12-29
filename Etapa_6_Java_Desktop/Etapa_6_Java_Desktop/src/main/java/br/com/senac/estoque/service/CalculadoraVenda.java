package br.com.senac.estoque.service;
import java.math.BigDecimal;
public class CalculadoraVenda {
 public BigDecimal calcularTotal(BigDecimal precoUnitario,int quantidade){
  if(precoUnitario==null||precoUnitario.signum()<0||quantidade<=0) throw new IllegalArgumentException("Valores da venda inválidos");
  return precoUnitario.multiply(BigDecimal.valueOf(quantidade)).setScale(2,java.math.RoundingMode.HALF_UP);
 }
}
