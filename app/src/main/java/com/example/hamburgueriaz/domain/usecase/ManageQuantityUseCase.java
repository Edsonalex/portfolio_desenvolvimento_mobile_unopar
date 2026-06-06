package com.example.hamburgueriaz.domain.usecase;

import com.example.hamburgueriaz.domain.repository.IOrderRepository;

/**
 * Caso de Uso: Gerenciar Quantidade
 */
public class ManageQuantityUseCase {
    private final IOrderRepository repository;

    public ManageQuantityUseCase(IOrderRepository repository) {
        this.repository = repository;
    }

    public void increment() {
        int newQty = repository.getQuantity() + 1;
        repository.setQuantity(newQty);
    }

    public void decrement() {
        int current = repository.getQuantity();
        if (current > 1) {
            int newQty = current - 1;
            repository.setQuantity(newQty);
        }
    }

    public int getQuantity() {
        return repository.getQuantity();
    }
}
