package com.example.hamburgueriaz.domain.usecase;

import android.annotation.SuppressLint;

import com.example.hamburgueriaz.domain.model.Order;

/**
 * Caso de Uso: Gerar Resumo do Pedido
 * Encapsula a lógica de formatação de texto para o resumo.
 */
public class GenerateSummaryUseCase {
    
    public interface StringProvider {
        String getString(int resId);
    }

    private final CalculatePriceUseCase calculatePriceUseCase;

    public GenerateSummaryUseCase(CalculatePriceUseCase calculatePriceUseCase) {
        this.calculatePriceUseCase = calculatePriceUseCase;
    }

    @SuppressLint("DefaultLocale")
    public String execute(Order order, StringProvider provider, int simId, int naoId) {
        String bacon = order.hasBacon() ? provider.getString(simId) : provider.getString(naoId);
        String queijo = order.hasCheese() ? provider.getString(simId) : provider.getString(naoId);
        String onionRings = order.hasOnionRings() ? provider.getString(simId) : provider.getString(naoId);
        
        double preco = calculatePriceUseCase.execute(order);

        return String.format(
            "%s\n\n━━━━━━━━━━━━━━━━━━━━━━━━━━━\nRESUMO DO PEDIDO\n━━━━━━━━━━━━━━━━━━━━━━━━━━━\n\nCliente: %s\nBacon: %s\nQueijo: %s\nOnion Rings: %s\nQuantidade: %d\nPreço Total: R$ %.2f\n\n━━━━━━━━━━━━━━━━━━━━━━━━━━━\nData/Hora: %s\n━━━━━━━━━━━━━━━━━━━━━━━━━━━",
            order.getFormattedOrderId(), 
            order.getClientName().isEmpty() ? "..." : order.getClientName(), 
            bacon, queijo, onionRings,
            order.getQuantity(), preco, order.getCreatedAtFormatted()
        );
    }
}
