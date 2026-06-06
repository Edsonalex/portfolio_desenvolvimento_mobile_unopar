package com.example.hamburgueriaz;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.example.hamburgueriaz.data.repository.OrderRepositoryImpl;
import com.example.hamburgueriaz.databinding.ActivityMainBinding;
import com.example.hamburgueriaz.domain.model.Order;
import com.example.hamburgueriaz.domain.repository.IOrderRepository;
import com.example.hamburgueriaz.domain.service.PriceCalculator;
import com.example.hamburgueriaz.domain.usecase.CalculatePriceUseCase;
import com.example.hamburgueriaz.domain.usecase.CancelOrderUseCase;
import com.example.hamburgueriaz.domain.usecase.GenerateSummaryUseCase;
import com.example.hamburgueriaz.domain.usecase.GetDraftOrderUseCase;
import com.example.hamburgueriaz.domain.usecase.ManageQuantityUseCase;
import com.example.hamburgueriaz.domain.usecase.SubmitOrderUseCase;
import com.example.hamburgueriaz.presentation.presenter.OrderPresenter;
import com.example.hamburgueriaz.presentation.util.ConfettiAnimationManager;
import com.example.hamburgueriaz.presentation.util.EmailIntentManager;
import com.example.hamburgueriaz.presentation.view.IOrderView;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.test.espresso.IdlingResource;
import androidx.test.espresso.idling.CountingIdlingResource;

import java.util.Objects;

/**
 * Activity Principal - Configura a Injeção de Dependência Manual para Clean Arch
 */
public class MainActivity extends AppCompatActivity implements IOrderView {

    private ActivityMainBinding binding;
    private OrderPresenter presenter;
    private final CountingIdlingResource idlingResource = new CountingIdlingResource("MainActivityIdle");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Injeção de Dependência Manual (Em um app real usaríamos Hilt ou Koin)
        IOrderRepository repository = new OrderRepositoryImpl();
        PriceCalculator priceCalculator = new PriceCalculator();
        
        CalculatePriceUseCase calculatePriceUseCase = new CalculatePriceUseCase(priceCalculator);
        ManageQuantityUseCase manageQuantityUseCase = new ManageQuantityUseCase(repository);
        SubmitOrderUseCase submitOrderUseCase = new SubmitOrderUseCase(repository);
        CancelOrderUseCase cancelOrderUseCase = new CancelOrderUseCase(repository);
        GenerateSummaryUseCase generateSummaryUseCase = new GenerateSummaryUseCase(calculatePriceUseCase);
        GetDraftOrderUseCase getDraftOrderUseCase = new GetDraftOrderUseCase(repository);
        
        presenter = new OrderPresenter(
                this, 
                calculatePriceUseCase, 
                manageQuantityUseCase, 
                submitOrderUseCase, 
                cancelOrderUseCase,
                generateSummaryUseCase,
                getDraftOrderUseCase
        );
        
        configurarListeners();
        presenter.exibirPrecoInicial();
    }

    private void configurarListeners() {
        binding.btnMenos.setOnClickListener(v -> presenter.diminuirQuantidade(obterDadosFormulario()));
        binding.btnMais.setOnClickListener(v -> presenter.aumentarQuantidade(obterDadosFormulario()));
        
        binding.chkBacon.setOnCheckedChangeListener((buttonView, isChecked) -> atualizarPreco());
        binding.chkQueijo.setOnCheckedChangeListener((buttonView, isChecked) -> atualizarPreco());
        binding.chkOnionRings.setOnCheckedChangeListener((buttonView, isChecked) -> atualizarPreco());
        
        binding.edtNome.addTextChangedListener(new android.text.TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {}
            @Override public void afterTextChanged(android.text.Editable s) {
                atualizarPreco();
            }
        });

        binding.btnEnviar.setOnClickListener(v -> presenter.enviarPedido(obterDadosFormulario()));
        binding.btnCancelar.setOnClickListener(v -> presenter.cancelarPedido(obterDadosFormulario()));
    }

    private void atualizarPreco() {
        presenter.atualizarPreco(obterDadosFormulario());
    }

    private Order obterDadosFormulario() {
        return new Order(
            Objects.requireNonNull(binding.edtNome.getText()).toString().trim(),
            binding.chkBacon.isChecked(),
            binding.chkQueijo.isChecked(),
            binding.chkOnionRings.isChecked(),
            Integer.parseInt(binding.txtQtdValue.getText().toString())
        );
    }

    @Override
    public void exibirPreco(double preco) {
        binding.txtPrecoFinal.setText(getString(R.string.preco_formatado, preco));
    }

    @Override
    public void exibirQuantidade(int quantidade) {
        binding.txtQtdValue.setText(String.valueOf(quantidade));
    }

    @Override
    public void exibirResumo(String resumo) {
        binding.txtResumoDetalhes.setText(resumo);
    }

    @Override
    public void exibirErro(String mensagem) {
        binding.edtNome.setError(mensagem);
        android.widget.Toast.makeText(this, mensagem, android.widget.Toast.LENGTH_SHORT).show();
    }

    @Override
    public void exibirExplosao() {
        idlingResource.increment();
        ConfettiAnimationManager.dispararExplosao(binding.konfettiView);
        // Pequeno atraso simulado para o efeito visual terminar no teste
        binding.konfettiView.postDelayed(idlingResource::decrement, 1000);
    }

    @Override
    public void exibirConfirmacaoCancelamento(String pedidoInfo, Runnable onConfirm) {
        new com.google.android.material.dialog.MaterialAlertDialogBuilder(this)
            .setTitle(R.string.cancelar_pedido)
            .setMessage(getString(R.string.confirmar_cancelamento_msg, pedidoInfo))
            .setPositiveButton(R.string.sim, (dialog, which) -> onConfirm.run())
            .setNegativeButton(R.string.nao, null)
            .show();
    }

    @Override
    public void iniciarEmailIntent(String nome, String resumo, boolean isCancelamento, String orderId) {
        EmailIntentManager.dispararIntentEmail(this, nome, resumo, isCancelamento, orderId);
        // Em testes, resolveActivity pode ser null. Limpamos se o intent foi aceito OU se estamos mockando.
        limparFormulario();
    }

    private void limparFormulario() {
        idlingResource.increment();
        binding.edtNome.setText("");
        binding.chkBacon.setChecked(false);
        binding.chkQueijo.setChecked(false);
        binding.chkOnionRings.setChecked(false);
        presenter.exibirPrecoInicial();
        idlingResource.decrement();
    }

    @NonNull
    @VisibleForTesting
    public IdlingResource getIdlingResource() {
        return idlingResource;
    }
}
