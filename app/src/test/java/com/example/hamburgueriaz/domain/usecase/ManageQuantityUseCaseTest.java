package com.example.hamburgueriaz.domain.usecase;

import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.*;

import com.example.hamburgueriaz.domain.repository.IOrderRepository;
import org.junit.Before;
import org.junit.Test;

/**
 * Testes para o Caso de Uso de Gerenciamento de Quantidade.
 * Valida as regras de negócio para incremento e decremento, 
 * garantindo que a quantidade nunca seja inferior a 1.
 */
public class ManageQuantityUseCaseTest {

    private IOrderRepository repository;
    private ManageQuantityUseCase useCase;

    @Before
    public void setUp() {
        repository = mock(IOrderRepository.class);
        useCase = new ManageQuantityUseCase(repository);
    }

    @Test
    public void increment_AumentaValorNoRepositorio() {
        when(repository.getQuantity()).thenReturn(1);
        
        useCase.increment();
        
        verify(repository).setQuantity(2);
    }

    @Test
    public void decrement_NaoDiminuiAbaixoDeUm() {
        when(repository.getQuantity()).thenReturn(1);
        
        useCase.decrement();
        
        // Não deve chamar setQuantity se já estiver no limite mínimo de 1
        verify(repository, never()).setQuantity(anyInt());
    }

    @Test
    public void decrement_DiminuiQuandoAcimaDeUm() {
        when(repository.getQuantity()).thenReturn(5);
        
        useCase.decrement();
        
        verify(repository).setQuantity(4);
    }
}
