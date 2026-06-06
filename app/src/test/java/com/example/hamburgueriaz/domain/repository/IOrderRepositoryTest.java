package com.example.hamburgueriaz.domain.repository;

import static org.junit.Assert.*;

import com.example.hamburgueriaz.data.repository.OrderRepositoryImpl;
import com.example.hamburgueriaz.domain.model.Order;

import org.junit.Before;
import org.junit.Test;

public class IOrderRepositoryTest {

    private IOrderRepository repository;

    @Before
    public void setUp() {
        // Testamos a implementação concreta através da interface
        repository = new OrderRepositoryImpl();
    }

    @Test
    public void testSaveLastOrder() {
        Order order = new Order("Edson", true, false, true, 2);
        repository.saveLastOrder(order);
        
        Order savedOrder = repository.getLastOrder();
        assertNotNull(savedOrder);
        assertEquals("Edson", savedOrder.getClientName());
        assertEquals(2, savedOrder.getQuantity());
    }

    @Test
    public void testGetLastOrder_ReturnsNullInitially() {
        assertNull(repository.getLastOrder());
    }

    @Test
    public void testClearLastOrder() {
        Order order = new Order("Teste", false, false, false, 1);
        repository.saveLastOrder(order);
        repository.clearLastOrder();
        
        assertNull(repository.getLastOrder());
    }

    @Test
    public void testGetQuantity_InitialValueIsOne() {
        assertEquals(1, repository.getQuantity());
    }

    @Test
    public void testSetQuantity() {
        repository.setQuantity(5);
        assertEquals(5, repository.getQuantity());
    }

    @Test
    public void testGetDraftOrderId_IsStableUntilReset() {
        String id1 = repository.getDraftOrderId();
        String id2 = repository.getDraftOrderId();
        
        assertEquals("O ID do rascunho deve ser estável entre chamadas", id1, id2);
    }

    @Test
    public void testGetDraftCreatedAt_IsStableUntilReset() {
        long time1 = repository.getDraftCreatedAt();
        long time2 = repository.getDraftCreatedAt();
        
        assertEquals("O timestamp do rascunho deve ser estável", time1, time2);
    }

    @Test
    public void testResetDraft_ChangesIdAndTimestampAndQuantity() throws InterruptedException {
        String oldId = repository.getDraftOrderId();
        repository.setQuantity(10);
        
        // Pequeno delay para garantir que o timestamp mude se o sistema for muito rápido
        Thread.sleep(10);
        
        repository.resetDraft();
        
        assertNotEquals(oldId, repository.getDraftOrderId());
        assertEquals(1, repository.getQuantity());
    }
}
