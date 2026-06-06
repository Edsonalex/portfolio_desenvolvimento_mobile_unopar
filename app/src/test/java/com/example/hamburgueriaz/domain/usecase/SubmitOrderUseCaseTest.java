package com.example.hamburgueriaz.domain.usecase;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

import com.example.hamburgueriaz.domain.model.Order;
import com.example.hamburgueriaz.domain.repository.IOrderRepository;
import org.junit.Before;
import org.junit.Test;

/**
 * Testes para o Caso de Uso de Finalização de Pedido.
 * Garante que apenas pedidos válidos sejam salvos e que o estado 
 * do rascunho seja resetado após a conclusão bem-sucedida.
 */
public class SubmitOrderUseCaseTest {

    private IOrderRepository repository;
    private SubmitOrderUseCase useCase;

    @Before
    public void setUp() {
        repository = mock(IOrderRepository.class);
        useCase = new SubmitOrderUseCase(repository);
    }

    @Test
    public void execute_PedidoValido_SalvaEReseta() {
        Order validOrder = new Order("Edson", false, false, false, 1);
        
        boolean result = useCase.execute(validOrder);
        
        assertTrue(result);
        verify(repository).saveLastOrder(validOrder);
        verify(repository).resetDraft();
    }

    @Test
    public void execute_PedidoInvalido_NaoSalva() {
        Order invalidOrder = new Order("", false, false, false, 1);
        
        boolean result = useCase.execute(invalidOrder);
        
        assertFalse(result);
        verify(repository, never()).saveLastOrder(any());
        verify(repository, never()).resetDraft();
    }
}
