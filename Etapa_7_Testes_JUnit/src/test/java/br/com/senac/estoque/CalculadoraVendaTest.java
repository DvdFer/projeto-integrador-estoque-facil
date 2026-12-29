package br.com.senac.estoque;
import static org.junit.jupiter.api.Assertions.*; import java.math.BigDecimal; import org.junit.jupiter.api.Test;
class CalculadoraVendaTest {
 private final CalculadoraVenda calculadora=new CalculadoraVenda();
 @Test void calculaTotalDeDoisItens(){assertEquals(new BigDecimal("179.80"),calculadora.calcularTotal(new BigDecimal("89.90"),2));}
 @Test void arredondaParaDuasCasas(){assertEquals(new BigDecimal("10.01"),calculadora.calcularTotal(new BigDecimal("3.336"),3));}
 @Test void rejeitaQuantidadeZero(){assertThrows(IllegalArgumentException.class,()->calculadora.calcularTotal(new BigDecimal("10.00"),0));}
 @Test void rejeitaPrecoNegativo(){assertThrows(IllegalArgumentException.class,()->calculadora.calcularTotal(new BigDecimal("-1.00"),1));}
}
