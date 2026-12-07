package com.example.modeloprovadm1;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivityExibeInfo extends AppCompatActivity {

    private TextView tvId, tvNome, tvAno, tvCor;
    private View vValidacao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main_exibe_info);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        // vinculação
        tvId = findViewById(R.id.tvId);
        tvNome = findViewById(R.id.tvNome);
        tvAno = findViewById(R.id.tvAno);
        tvCor = findViewById(R.id.tvCor);
        vValidacao = findViewById(R.id.vValidacao);

        // RECEBE os dados da outra tela (mesmas chaves do putExtra!)
        Intent it = getIntent();
        String id = it.getStringExtra("id");
        String nome = it.getStringExtra("nome");
        String ano = it.getStringExtra("ano");
        String cor = it.getStringExtra("cor");

        // exibe tudo em TextView
        tvId.setText("Id: " + id);
        tvNome.setText("Nome: " + nome);
        tvAno.setText("Ano de descoberta: " + ano);
        tvCor.setText("Cor: " + cor);

        // VIEW DE VALIDAÇÃO: verde se tudo preenchido, vermelho se faltou algo
        boolean campoVazio = id.isEmpty() || nome.isEmpty() || ano.isEmpty()
                || cor.equals("Cor não selecionada");
        if (campoVazio) {
            vValidacao.setBackgroundColor(Color.RED);
        } else {
            vValidacao.setBackgroundColor(Color.GREEN);
        }
    }

    // ligado no XML: android:onClick="VoltarLista"
    public void VoltarLista(View v) {
        Intent it = new Intent(getApplicationContext(), MainActivityInicialLogado.class);
        // volta para a lista que já estava aberta (não cria outra por cima)
        it.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        startActivity(it);
        finish();
    }
}
