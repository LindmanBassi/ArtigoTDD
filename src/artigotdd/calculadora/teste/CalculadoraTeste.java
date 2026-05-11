package artigotdd.calculadora.teste;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import artigotdd.calculadora.Calculadora;

public class CalculadoraTeste {

    @Test
    public void deveriaSomarDoisValoresPassados() {

        Calculadora calculadora = new Calculadora();

        int valorA = 2;
        int valorB = 3;

        int soma = calculadora.soma(valorA, valorB);

        assertEquals(5, soma);
    }
    
    @Test
    public void deveriaSubtrairDoisValoresPassados() {

        Calculadora calculadora = new Calculadora();

        int valorA = 5;
        int valorB = 3;

        int subtracao = calculadora.subtrai(valorA, valorB);

        assertEquals(2, subtracao);
    }
    
    
    @Test
    public void deveriaDividirDoisValoresPassados() throws Exception {
            int valorA = 6;
        int valorB = 3;
        Calculadora calculadora = new Calculadora();
        int divisao = calculadora.divide(valorA, valorB);

        assertEquals(2, divisao);
    }

    @Test(expected = ArithmeticException.class)
    public void deveriaLancarUmaExcecaoIndicandoFalhaAoDividirUmNumeroPorZero()
            throws Exception {
        int valorA = 6;
        int valorB = 0;
        Calculadora calculadora = new Calculadora();
        calculadora.divide(valorA, valorB);
    }
    
}