package com.example.hamburgueriaz;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.closeSoftKeyboard;
import static androidx.test.espresso.action.ViewActions.scrollTo;
import static androidx.test.espresso.action.ViewActions.typeText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.intent.Intents.intending;
import static androidx.test.espresso.intent.matcher.IntentMatchers.anyIntent;
import static androidx.test.espresso.matcher.ViewMatchers.hasErrorText;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

import android.app.Activity;
import android.app.Instrumentation;

import androidx.test.espresso.IdlingRegistry;
import androidx.test.espresso.intent.Intents;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.After;
import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

@RunWith(AndroidJUnit4.class)
public class MainActivityTest {

    @Rule
    public ActivityScenarioRule<MainActivity> activityRule =
            new ActivityScenarioRule<>(MainActivity.class);

    @Before
    public void setUp() {
        Intents.init();
        intending(anyIntent()).respondWith(
                new Instrumentation.ActivityResult(Activity.RESULT_OK, null));
        
        // Registra o IdlingResource para Espresso esperar por operações assíncronas
        activityRule.getScenario().onActivity(activity -> 
            IdlingRegistry.getInstance().register(activity.getIdlingResource()));
    }

    @After
    public void tearDown() {
        activityRule.getScenario().onActivity(activity -> 
            IdlingRegistry.getInstance().unregister(activity.getIdlingResource()));
        Intents.release();
    }

    @Test
    public void clicarBotaoMaisMenos_Quantidade() {
        onView(withId(R.id.btnMais)).perform(click());
        onView(withId(R.id.btnMenos)).perform(click());
        onView(withId(R.id.txtQtdValue)).check(matches(withText("1")));
    }

    @Test
    public void marcarCheckboxes_Valor () {
        onView(withId(R.id.chkBacon)).perform(click());
        onView(withId(R.id.chkQueijo)).perform(click());
        onView(withId(R.id.chkOnionRings)).perform(click());
        onView(withId(R.id.txtPrecoFinal)).check(matches(withText("R$ 27,00")));
    }

    @Test
    public void preencherNomeEClicarEnviar_exibeResumo() {
        String nomeTeste = "Edson Teste";

        onView(withId(R.id.edtNome))
                .perform(typeText(nomeTeste), closeSoftKeyboard());

        // Agora o Espresso espera automaticamente o formulário limpar graças ao IdlingResource
        onView(withId(R.id.btnEnviar)).perform(scrollTo(), click());

        // Verifica se o formulário foi limpo
        onView(withId(R.id.edtNome)).check(matches(withText("")));
    }

    /**
     * Testa o estado de erro quando o usuário esquece de digitar o nome.
     * Verifica se o alerta visual é exibido corretamente no campo de texto.
     */
    @Test
    public void clicarEnviar_SemNome_exibeAviso() {
        onView(withId(R.id.btnEnviar)).perform(scrollTo(), click());
        
        // Verifica se o erro "Por favor, digite seu nome" aparece no campo
        onView(withId(R.id.edtNome)).check(matches(hasErrorText("Por favor, digite seu nome")));
    }

    /**
     * Testa a sincronização em tempo real do resumo.
     * Garante que ao digitar o nome, o texto de resumo no final da tela mude instantaneamente.
     */
    @Test
    public void digitarNome_atualizaResumoEmTempoReal() {
        String nome = "Burger Lover";
        onView(withId(R.id.edtNome)).perform(typeText(nome), closeSoftKeyboard());
        
        // Verifica se o nome aparece no bloco de resumo
        onView(withId(R.id.txtResumoDetalhes)).check(matches(withText(org.hamcrest.Matchers.containsString(nome))));
    }
}
