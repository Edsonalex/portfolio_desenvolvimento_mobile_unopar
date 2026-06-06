package com.example.hamburgueriaz.domain.service;

import com.example.hamburgueriaz.domain.model.Order;

public class PriceCalculator {
    private static final double PRECO_BASE = 20.0;
    private static final double PRECO_BACON = 2.0;
    private static final double PRECO_QUEIJO = 2.0;
    private static final double PRECO_ONION_RINGS = 3.0;

    public double calcularPrecoTotal(Order order) {
        double precoAdicionais = 0;
        if (order.hasBacon()) precoAdicionais += PRECO_BACON;
        if (order.hasCheese()) precoAdicionais += PRECO_QUEIJO;
        if (order.hasOnionRings()) precoAdicionais += PRECO_ONION_RINGS;
        return (PRECO_BASE + precoAdicionais) * order.getQuantity();
    }
}
