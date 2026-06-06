package com.example.hamburgueriaz.domain.repository;

import com.example.hamburgueriaz.domain.model.Order;

/**
 * Interface do Repositório (Domain Layer)
 * Define como os dados são acessados sem expor a implementação.
 */
public interface IOrderRepository {
    void saveLastOrder(Order order);
    Order getLastOrder();
    void clearLastOrder();
    
    int getQuantity();
    void setQuantity(int quantity);
    
    String getDraftOrderId();
    long getDraftCreatedAt();
    void resetDraft();
}
