package com.example.modeloprovadm1;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivityFormulario extends AppCompatActivity {

    private EditText etNome, etAno;
    private Spinner spCor;
    private ArrayAdapter<String> adaptadorSpinner;

    Button btSalvar;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main_formulario);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        etAno = findViewById(R.id.etAnoDescoberta);
        etNome = findViewById(R.id.etNome);
        spCor = findViewById(R.id.spinner);
        btSalvar = findViewById(R.id.button2);

        adaptadorSpinner = new ArrayAdapter<>(getApplicationContext(), android.R.layout.simple_list_item_1);
        spCor.setAdapter(adaptadorSpinner);
        adaptadorSpinner.add("Cor não selecionada");
        adaptadorSpinner.add("Amarela");
        adaptadorSpinner.add("Verde");
        adaptadorSpinner.add("Vermelha");
        adaptadorSpinner.add("Azul");

        btSalvar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String ano = etAno.getText().toString();
                String nome = etNome.getText().toString();
                String cor = spCor.getSelectedItem().toString();
                // criar uma intent e coloca infos dentro
                Intent it = new Intent(getApplicationContext(), MainActivityExibeInfo.class);
                it.putExtra("ano",ano);
                it.putExtra("nome",nome);
                it.putExtra("cor",cor);
                //Flor flor = new Flor();
                //flor.nome = nome;
                //flor.anoDescoberta = Integer.getInteger(ano);
                //flor.cor = cor;
                //it.putExtra("flor",flor);
                startActivity(it);
            }
        });
    }
}