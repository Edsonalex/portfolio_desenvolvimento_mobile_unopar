package com.example.hamburgueriaz.domain.service;

import static org.junit.Assert.assertEquals;

import com.example.hamburgueriaz.domain.model.Order;

import org.junit.Before;
import org.junit.Test;

public class PriceCalculatorTest {

    private PriceCalculator calculator;

    @Before
    public void setUp() {
        calculator = new PriceCalculator();
    }

    @Test
    public void calcularPrecoTotal_apenasHamburguerBase_retornaPrecoCorreto() {
        // Preço base: 20.0, Qtd: 1
        Order order = new Order("João", false, false, false, 1);
        double preco = calculator.calcularPrecoTotal(order);
        assertEquals(20.0, preco, 0.001);
    }

    @Test
    public void calcularPrecoTotal_comTodosAdicionais_retornaPrecoSomado() {
        // Base (20) + Bacon (2) + Queijo (2) + Onion (3) = 27.0
        Order order = new Order("Maria", true, true, true, 1);
        double preco = calculator.calcularPrecoTotal(order);
        assertEquals(27.0, preco, 0.001);
    }

    @Test
    public void calcularPrecoTotal_multiplasUnidades_multiplicaCorretamente() {
        // (Base 20 + Bacon 2) * 3 = 66.0
        Order order = new Order("Carlos", true, false, false, 3);
        double preco = calculator.calcularPrecoTotal(order);
        assertEquals(66.0, preco, 0.001);
    }
}
