package com.example.modeloprovadm1;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivityExibeInfo extends AppCompatActivity {

    private TextView tvNome,tvAno,tvCor;
    private CardView cvValidacao;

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
        // vinculacao
        tvNome = findViewById(R.id.tvNome);
        tvAno = findViewById(R.id.tvAno);
        tvCor = findViewById(R.id.tvCor);
        cvValidacao = findViewById(R.id.cardCor);
        // pegar as infos da outra telarr
        Intent it = getIntent();
        String ano = it.getStringExtra("ano");
        String nome = it.getStringExtra("nome");
        String cor = it.getStringExtra("cor");

        tvNome.setText(nome);
        tvAno.setText(ano);
        tvCor.setText(cor);

        Boolean campoVazio = false;
        if(nome.isEmpty() || ano.isEmpty() || cor.equals("Cor não selecionada")){
            campoVazio = true;
        }

        if (campoVazio){
            cvValidacao.setCardBackgroundColor(Color.RED);
        } else {
            cvValidacao.setCardBackgroundColor(Color.GREEN);
        }
    }

    public void VoltarMenu(View v){
        Intent it = new Intent(getApplicationContext(),MainActivityInicialLogado.class);
        startActivity(it);
    }
}