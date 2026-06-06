package com.example.hamburgueriaz.domain.usecase;

import com.example.hamburgueriaz.domain.model.Order;
import com.example.hamburgueriaz.domain.repository.IOrderRepository;

/**
 * Caso de Uso: Obter Pedido Rascunho Atual
 * Garante que o ID e a data de criação sejam estáveis durante a edição.
 */
public class GetDraftOrderUseCase {
    private final IOrderRepository repository;

    public GetDraftOrderUseCase(IOrderRepository repository) {
        this.repository = repository;
    }

    public Order execute(String clientName, boolean bacon, boolean cheese, boolean onionRings) {
        return new Order(
            repository.getDraftOrderId(),
            repository.getDraftCreatedAt(),
            clientName,
            bacon,
            cheese,
            onionRings,
            repository.getQuantity()
        );
    }
}
