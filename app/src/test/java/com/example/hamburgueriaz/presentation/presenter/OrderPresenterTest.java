package com.example.hamburgueriaz.presentation.presenter;

import static org.mockito.Mockito.*;

import android.content.Context;
import com.example.hamburgueriaz.domain.model.Order;
import com.example.hamburgueriaz.domain.usecase.*;
import com.example.hamburgueriaz.presentation.view.IOrderView;
import org.junit.Before;
import org.junit.Test;
import org.mockito.Answers;

/**
 * Testes de Orquestração do Presenter utilizando Mockito.
 * Verifica se o Presenter coordena corretamente as chamadas entre 
 * a View e os Casos de Uso durante o ciclo de vida da tela.
 */
public class OrderPresenterTest {

    private IOrderView view;
    private Context context;
    private CalculatePriceUseCase calculatePriceUseCase;
    private ManageQuantityUseCase manageQuantityUseCase;
    private SubmitOrderUseCase submitOrderUseCase;
    private CancelOrderUseCase cancelOrderUseCase;
    private GenerateSummaryUseCase generateSummaryUseCase;
    private GetDraftOrderUseCase getDraftOrderUseCase;
    
    private OrderPresenter presenter;

    @Before
    public void setUp() {
        view = mock(IOrderView.class);
        // Criamos um mock do Context que também implementa IOrderView para evitar o ClassCastException
        context = mock(Context.class, withSettings().extraInterfaces(IOrderView.class));
        
        calculatePriceUseCase = mock(CalculatePriceUseCase.class);
        manageQuantityUseCase = mock(ManageQuantityUseCase.class);
        submitOrderUseCase = mock(SubmitOrderUseCase.class);
        cancelOrderUseCase = mock(CancelOrderUseCase.class);
        generateSummaryUseCase = mock(GenerateSummaryUseCase.class);
        getDraftOrderUseCase = mock(GetDraftOrderUseCase.class);

        presenter = new OrderPresenter(context, calculatePriceUseCase, manageQuantityUseCase, 
                submitOrderUseCase, cancelOrderUseCase, generateSummaryUseCase, getDraftOrderUseCase);
        
        // Injetando o mock correto da View no campo privado do Presenter via Reflection
        // para garantir que não usemos o mock do contexto que criamos apenas para o construtor.
        try {
            java.lang.reflect.Field field = OrderPresenter.class.getDeclaredField("view");
            field.setAccessible(true);
            field.set(presenter, view);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    public void exibirPrecoInicial_ChamaMetodosDaView() {
        Order draft = new Order("", false, false, false, 1);
        when(getDraftOrderUseCase.execute(anyString(), anyBoolean(), anyBoolean(), anyBoolean()))
                .thenReturn(draft);
        
        presenter.exibirPrecoInicial();
        
        verify(view).exibirPreco(anyDouble());
        verify(view).exibirQuantidade(1);
        verify(view).exibirResumo(any());
    }

    @Test
    public void enviarPedido_PedidoInvalido_ExibeErro() {
        Order invalidOrder = new Order("", false, false, false, 1);
        // Garante que o rascunho retornado pelo Presenter também seja o inválido
        when(getDraftOrderUseCase.execute(anyString(), anyBoolean(), anyBoolean(), anyBoolean()))
                .thenReturn(invalidOrder);
        when(submitOrderUseCase.execute(invalidOrder)).thenReturn(false);
        when(context.getString(anyInt())).thenReturn("Erro");
        
        presenter.enviarPedido(invalidOrder);
        
        verify(view).exibirErro("Erro");
        verify(view, never()).exibirExplosao();
    }
}
