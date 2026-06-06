package com.example.hamburgueriaz.domain.model;

import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Testes de Unidade para a Entidade Order.
 * Verifica a integridade dos dados, validação de campos obrigatórios 
 * e a correta formatação dos identificadores únicos do pedido.
 */
public class OrderTest {

    @Test
    public void isValid_ComDadosCompletos_RetornaTrue() {
        Order order = new Order("Edson", true, false, false, 1);
        assertTrue("Pedido com nome e quantidade deve ser válido", order.isValid());
    }

    @Test
    public void isValid_ComNomeVazio_RetornaFalse() {
        Order order = new Order("", true, false, false, 1);
        assertFalse("Pedido com nome vazio não deve ser válido", order.isValid());
    }

    @Test
    public void getOrderIdShort_RetornaOitoCaracteresMaiusculos() {
        Order order = new Order("Teste", false, false, false, 1);
        String shortId = order.getOrderIdShort();
        
        assertEquals("O ID curto deve ter 8 caracteres", 8, shortId.length());
        assertEquals("O ID curto deve estar em caixa alta", shortId.toUpperCase(), shortId);
    }

    @Test
    public void getFormattedOrderId_ContemPrefixoCorreto() {
        Order order = new Order("Teste", false, false, false, 1);
        String formatted = order.getFormattedOrderId();
        
        assertTrue("O ID formatado deve começar com PEDIDO #", formatted.startsWith("PEDIDO #"));
    }
}
