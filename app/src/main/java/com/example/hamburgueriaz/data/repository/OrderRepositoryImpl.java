package com.example.hamburgueriaz.data.repository;

import static java.lang.System.*;

import com.example.hamburgueriaz.domain.model.Order;
import com.example.hamburgueriaz.domain.repository.IOrderRepository;

/**
 * Implementação do Repositório (Data Layer)
 * Gerencia o estado em memória (poderia ser um banco de dados ou API).
 */
public class OrderRepositoryImpl implements IOrderRepository {
    
    private Order lastOrder;
    private int quantity = 1;
    private String draftOrderId;
    private long draftCreatedAt;

    public OrderRepositoryImpl() {
        draftOrderId = java.util.UUID.randomUUID().toString();
        draftCreatedAt = currentTimeMillis();
    }

    @Override
    public void saveLastOrder(Order order) {
        this.lastOrder = order;
    }

    @Override
    public Order getLastOrder() {
        return lastOrder;
    }

    @Override
    public void clearLastOrder() {
        this.lastOrder = null;
    }

    @Override
    public int getQuantity() {
        return quantity;
    }

    @Override
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public String getDraftOrderId() {
        return draftOrderId;
    }

    @Override
    public long getDraftCreatedAt() {
        return draftCreatedAt;
    }

    @Override
    public void resetDraft() {
        this.draftOrderId = java.util.UUID.randomUUID().toString();
        this.draftCreatedAt = currentTimeMillis();
        this.quantity = 1;
    }
}
