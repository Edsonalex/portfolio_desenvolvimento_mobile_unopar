package com.example.hamburgueriaz.presentation.presenter;

import android.annotation.SuppressLint;
import android.content.Context;
import com.example.hamburgueriaz.R;
import com.example.hamburgueriaz.domain.model.Order;
import com.example.hamburgueriaz.domain.usecase.CalculatePriceUseCase;
import com.example.hamburgueriaz.domain.usecase.CancelOrderUseCase;
import com.example.hamburgueriaz.domain.usecase.ManageQuantityUseCase;
import com.example.hamburgueriaz.domain.usecase.SubmitOrderUseCase;
import com.example.hamburgueriaz.domain.usecase.GenerateSummaryUseCase;
import com.example.hamburgueriaz.domain.usecase.GetDraftOrderUseCase;
import com.example.hamburgueriaz.presentation.view.IOrderView;

/**
 * Presenter Refatorado para Clean Architecture
 * Agora depende apenas de Casos de Uso (Interactors) e utiliza o modelo Order.
 */
public class OrderPresenter {

    private final IOrderView view;
    private final Context context;
    
    // Casos de Uso
    private final CalculatePriceUseCase calculatePriceUseCase;
    private final ManageQuantityUseCase manageQuantityUseCase;
    private final SubmitOrderUseCase submitOrderUseCase;
    private final CancelOrderUseCase cancelOrderUseCase;
    private final GenerateSummaryUseCase generateSummaryUseCase;
    private final GetDraftOrderUseCase getDraftOrderUseCase;

    public OrderPresenter(Context context, 
                          CalculatePriceUseCase calculatePriceUseCase,
                          ManageQuantityUseCase manageQuantityUseCase,
                          SubmitOrderUseCase submitOrderUseCase,
                          CancelOrderUseCase cancelOrderUseCase,
                          GenerateSummaryUseCase generateSummaryUseCase,
                          GetDraftOrderUseCase getDraftOrderUseCase) {
        this.context = context;
        this.view = (IOrderView) context;
        this.calculatePriceUseCase = calculatePriceUseCase;
        this.manageQuantityUseCase = manageQuantityUseCase;
        this.submitOrderUseCase = submitOrderUseCase;
        this.cancelOrderUseCase = cancelOrderUseCase;
        this.generateSummaryUseCase = generateSummaryUseCase;
        this.getDraftOrderUseCase = getDraftOrderUseCase;
    }

    /**
     * Exibe o estado inicial do pedido na tela.
     */
    public void exibirPrecoInicial() {
        Order draft = getDraftOrderUseCase.execute("", false, false, false);
        view.exibirPreco(calculatePriceUseCase.execute(draft));
        view.exibirQuantidade(draft.getQuantity());
        atualizarResumoEmTempoReal(draft);
    }

    /**
     * Incrementa a quantidade e atualiza a UI.
     */
    public void aumentarQuantidade(Order currentFormOrder) {
        manageQuantityUseCase.increment();
        atualizarPreco(currentFormOrder);
    }

    /**
     * Decrementa a quantidade e atualiza a UI.
     */
    public void diminuirQuantidade(Order currentFormOrder) {
        manageQuantityUseCase.decrement();
        atualizarPreco(currentFormOrder);
    }

    /**
     * Atualiza o preço e o resumo visual com base no estado atual da View.
     */
    public void atualizarPreco(Order currentOrderState) {
        // Sincroniza os dados do formulário com a quantidade persistida no repositório
        Order draft = getDraftOrderUseCase.execute(
                currentOrderState.getClientName(),
                currentOrderState.hasBacon(),
                currentOrderState.hasCheese(),
                currentOrderState.hasOnionRings()
        );
        
        view.exibirQuantidade(draft.getQuantity());
        double preco = calculatePriceUseCase.execute(draft);
        view.exibirPreco(preco);
        atualizarResumoEmTempoReal(draft);
    }

    /**
     * Atualiza apenas o bloco de texto do resumo.
     */
    private void atualizarResumoEmTempoReal(Order order) {
        String resumo = generateSummaryUseCase.execute(
            order,
            id -> context.getString(id),
            R.string.sim, 
            R.string.nao
        );
        view.exibirResumo(resumo);
    }

    /**
     * Finaliza e envia o pedido.
     */
    public void enviarPedido(Order currentFormOrder) {
        Order orderToSubmit = getDraftOrderUseCase.execute(
                currentFormOrder.getClientName(),
                currentFormOrder.hasBacon(),
                currentFormOrder.hasCheese(),
                currentFormOrder.hasOnionRings()
        );
        
        if (!submitOrderUseCase.execute(orderToSubmit)) {
            view.exibirErro(context.getString(R.string.erro_nome_vazio));
            return;
        }

        String resumo = gerarResumo(orderToSubmit);
        view.exibirResumo(resumo);
        view.exibirExplosao();

        view.iniciarEmailIntent(orderToSubmit.getClientName(), resumo, false, orderToSubmit.getOrderId());
    }

    /**
     * Inicia o fluxo de cancelamento com confirmação.
     */
    public void cancelarPedido(Order currentFormOrder) {
        String infoPedido = (manageQuantityUseCase.getQuantity() > 0) ? 
                "pedido de " + (currentFormOrder.getClientName().isEmpty() ? "..." : currentFormOrder.getClientName()) : "pedido";
        
        view.exibirConfirmacaoCancelamento(infoPedido, () -> executarCancelamento(currentFormOrder));
    }

    /**
     * Executa o cancelamento efetivo após a confirmação.
     */
    private void executarCancelamento(Order currentFormOrder) {
        Order lastPersistedOrder = cancelOrderUseCase.execute();
        
        String clienteNome = currentFormOrder.getClientName();
        String pedidoDesc = (lastPersistedOrder != null) ? 
                lastPersistedOrder.getFormattedOrderId() : "PEDIDO";

        String resumoCancelamento = String.format(
            "Cliente: %s\nPedido Cancelado: %s\n\nData/Hora: %s",
            clienteNome.isEmpty() ? "..." : clienteNome, pedidoDesc, obterDataHoraFormatada()
        );
        
        view.exibirResumo(resumoCancelamento);

        String orderId = (lastPersistedOrder != null) ? lastPersistedOrder.getOrderId() : "";
        view.iniciarEmailIntent(clienteNome, resumoCancelamento, true, orderId);
    }

    @SuppressLint("DefaultLocale")
    private String gerarResumo(Order order) {
        String bacon = order.hasBacon() ? context.getString(R.string.sim) : context.getString(R.string.nao);
        String queijo = order.hasCheese() ? context.getString(R.string.sim) : context.getString(R.string.nao);
        String onionRings = order.hasOnionRings() ? context.getString(R.string.sim) : context.getString(R.string.nao);
        
        double preco = calculatePriceUseCase.execute(order);

        return String.format(
            "%s\n\n━━━━━━━━━━━━━━━━━━━━━━━━━━━\nRESUMO DO PEDIDO\n━━━━━━━━━━━━━━━━━━━━━━━━━━━\n\nCliente: %s\nBacon: %s\nQueijo: %s\nOnion Rings: %s\nQuantidade: %d\nPreço Total: R$ %.2f\n\n━━━━━━━━━━━━━━━━━━━━━━━━━━━\nData/Hora: %s\n━━━━━━━━━━━━━━━━━━━━━━━━━━━",
            order.getFormattedOrderId(), order.getClientName(), bacon, queijo, onionRings,
            order.getQuantity(), preco, order.getCreatedAtFormatted()
        );
    }

    private String obterDataHoraFormatada() {
        java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat(
            "dd/MM/yyyy HH:mm:ss", java.util.Locale.getDefault()
        );
        return sdf.format(new java.util.Date());
    }
}
