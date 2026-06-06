package com.example.hamburgueriaz.domain.usecase;

import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.*;

import com.example.hamburgueriaz.domain.model.Order;
import org.junit.Before;
import org.junit.Test;

/**
 * Testes para o Caso de Uso de Geração de Resumo.
 * Valida a formatação do texto final e a substituição dinâmica 
 * de termos como "Sim" e "Não" baseados na seleção do usuário.
 */
public class GenerateSummaryUseCaseTest {

    private CalculatePriceUseCase calculatePriceUseCase;
    private GenerateSummaryUseCase useCase;
    private GenerateSummaryUseCase.StringProvider stringProvider;

    @Before
    public void setUp() {
        calculatePriceUseCase = mock(CalculatePriceUseCase.class);
        useCase = new GenerateSummaryUseCase(calculatePriceUseCase);
        stringProvider = mock(GenerateSummaryUseCase.StringProvider.class);
        
        // Configura retornos padrão para os textos de sim/não
        when(stringProvider.getString(anyInt())).thenAnswer(invocation -> {
            int id = invocation.getArgument(0);
            return id == 1 ? "Sim" : "Não"; // IDs fakes para teste
        });
    }

    @Test
    public void execute_GeraResumoComDadosCorretos() {
        Order order = new Order("Edson", true, false, false, 2);
        when(calculatePriceUseCase.execute(order)).thenReturn(44.0);
        
        String summary = useCase.execute(order, stringProvider, 1, 0);
        
        assertTrue(summary.contains("Cliente: Edson"));
        assertTrue(summary.contains("Bacon: Sim"));
        assertTrue(summary.contains("Queijo: Não"));
        assertTrue(summary.contains("Preço Total: R$ 44,00"));
    }

    @Test
    public void execute_NomeVazio_ExibePontinhos() {
        Order order = new Order("", false, false, false, 1);
        
        String summary = useCase.execute(order, stringProvider, 1, 0);
        
        assertTrue(summary.contains("Cliente: ..."));
    }
}
