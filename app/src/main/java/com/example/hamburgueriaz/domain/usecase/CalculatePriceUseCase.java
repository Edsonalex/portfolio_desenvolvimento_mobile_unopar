package com.example.hamburgueriaz.domain.usecase;

import com.example.hamburgueriaz.domain.model.Order;
import com.example.hamburgueriaz.domain.service.PriceCalculator;

/**
 * Caso de Uso: Calcular Preço
 */
public class CalculatePriceUseCase {
    private final PriceCalculator priceCalculator;

    public CalculatePriceUseCase(PriceCalculator priceCalculator) {
        this.priceCalculator = priceCalculator;
    }

    public double execute(Order order) {
        return priceCalculator.calcularPrecoTotal(order);
    }
}
