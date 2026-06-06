package com.example.hamburgueriaz.presentation.view;

/**
 * Interface de View do Padrão MVP
 */
public interface IOrderView {
    
    void exibirPreco(double preco);
    
    void exibirQuantidade(int quantidade);
    
    void exibirResumo(String resumo);
    
    void exibirErro(String mensagem);
    
    void exibirExplosao();

    void exibirConfirmacaoCancelamento(String pedidoInfo, Runnable onConfirm);
    
    void iniciarEmailIntent(String nome, String resumo, boolean isCancelamento, String orderId);
}
