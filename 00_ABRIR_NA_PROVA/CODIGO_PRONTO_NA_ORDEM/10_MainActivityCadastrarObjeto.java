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

public class MainActivityCadastrarObjeto extends AppCompatActivity {

    private EditText etId, etNome, etAno;
    private Spinner spCor;
    private Button btSalvar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main_cadastrar_objeto);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        // vinculações
        etId = findViewById(R.id.etId);
        etNome = findViewById(R.id.etNome);
        etAno = findViewById(R.id.etAno);
        spCor = findViewById(R.id.spCor);
        btSalvar = findViewById(R.id.btSalvar);

        // SPINNER: adaptador com as opções (a 1ª = "nada selecionado")
        ArrayAdapter<String> adaptadorSpinner = new ArrayAdapter<>(
                getApplicationContext(), android.R.layout.simple_list_item_1);
        spCor.setAdapter(adaptadorSpinner);
        adaptadorSpinner.add("Cor não selecionada");
        adaptadorSpinner.add("Amarela");
        adaptadorSpinner.add("Verde");
        adaptadorSpinner.add("Vermelha");
        adaptadorSpinner.add("Azul");

        btSalvar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String id = etId.getText().toString();
                String nome = etNome.getText().toString();
                String ano = etAno.getText().toString();
                String cor = spCor.getSelectedItem().toString();

                /* SE A PROVA PEDIR "TODOS OS CAMPOS OBRIGATÓRIOS", descomente:
                if (nome.isEmpty()) {
                    etNome.setError("Campo obrigatório");
                    etNome.requestFocus();
                    return;
                }
                if (spCor.getSelectedItemPosition() == 0) {
                    Toast.makeText(getApplicationContext(), "Selecione a cor!", Toast.LENGTH_SHORT).show();
                    return;
                }
                finish(); // volta para a lista
                */

                // envia os dados para a tela de exibição
                Intent it = new Intent(getApplicationContext(), MainActivityExibeInfo.class);
                it.putExtra("id", id);
                it.putExtra("nome", nome);
                it.putExtra("ano", ano);
                it.putExtra("cor", cor);
                startActivity(it);
            }
        });
    }
}
