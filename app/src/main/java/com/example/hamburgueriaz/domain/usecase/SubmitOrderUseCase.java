package com.example.hamburgueriaz.domain.usecase;

import com.example.hamburgueriaz.domain.model.Order;
import com.example.hamburgueriaz.domain.repository.IOrderRepository;

/**
 * Caso de Uso: Finalizar Pedido
 */
public class SubmitOrderUseCase {
    private final IOrderRepository repository;

    public SubmitOrderUseCase(IOrderRepository repository) {
        this.repository = repository;
    }

    public boolean execute(Order order) {
        if (order.isValid()) {
            repository.saveLastOrder(order);
            repository.resetDraft(); // Gera novo ID para o próximo pedido
            return true;
        }
        return false;
    }
}
