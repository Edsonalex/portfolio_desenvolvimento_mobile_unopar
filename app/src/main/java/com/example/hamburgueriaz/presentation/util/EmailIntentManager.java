package com.example.hamburgueriaz.presentation.util;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;
import com.example.hamburgueriaz.R;

public class EmailIntentManager {
    public static void dispararIntentEmail(Context context, String nome, String resumo, boolean isCancelamento, String orderId) {
        String assunto;
        if (isCancelamento) {
            assunto = context.getString(R.string.email_assunto_cancelamento, nome);
        } else {
            assunto = context.getString(R.string.email_assunto, nome);
        }
        
        if (orderId != null && !orderId.isEmpty()) {
            assunto += " (#" + orderId.substring(0, 8).toUpperCase() + ")";
        }

        Intent intent = new Intent(Intent.ACTION_SENDTO);
        intent.setData(Uri.parse("mailto:")); 
        intent.putExtra(Intent.EXTRA_EMAIL, new String[]{"vendas@hamburgueriaz.com.br"});
        intent.putExtra(Intent.EXTRA_SUBJECT, assunto);
        intent.putExtra(Intent.EXTRA_TEXT, resumo);

        if (intent.resolveActivity(context.getPackageManager()) != null) {
            String chooserTitle = isCancelamento ? context.getString(R.string.cancelar_pedido) : context.getString(R.string.fazer_pedido);
            context.startActivity(Intent.createChooser(intent, chooserTitle));
        } else {
            Toast.makeText(context, R.string.email_nao_encontrado, Toast.LENGTH_LONG).show();
        }
    }
}
