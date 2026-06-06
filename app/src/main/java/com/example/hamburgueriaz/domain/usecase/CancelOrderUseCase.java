package com.example.hamburgueriaz.domain.usecase;

import com.example.hamburgueriaz.domain.model.Order;
import com.example.hamburgueriaz.domain.repository.IOrderRepository;

/**
 * Caso de Uso: Cancelar Pedido
 */
public class CancelOrderUseCase {
    private final IOrderRepository repository;

    public CancelOrderUseCase(IOrderRepository repository) {
        this.repository = repository;
    }

    public Order execute() {
        Order lastOrder = repository.getLastOrder();
        repository.clearLastOrder();
        repository.resetDraft();
        return lastOrder;
    }
}
