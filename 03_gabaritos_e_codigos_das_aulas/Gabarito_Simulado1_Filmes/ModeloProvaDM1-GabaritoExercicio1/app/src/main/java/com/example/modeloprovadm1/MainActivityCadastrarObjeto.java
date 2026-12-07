package com.example.modeloprovadm1;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivityCadastrarObjeto extends AppCompatActivity {

    public EditText etNome, etDuracao;
    public Spinner spGenero;

    Button btSalvar;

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
         etDuracao = findViewById(R.id.txtDuracao);
         etNome = findViewById(R.id.txtNome);
         spGenero = findViewById(R.id.spinner);
         btSalvar = findViewById(R.id.button);

        ArrayAdapter<String> adapterSpinner = new ArrayAdapter<>(getApplicationContext(), android.R.layout.simple_list_item_1);
        spGenero.setAdapter(adapterSpinner);
        adapterSpinner.add("Gênero não selecionado");
        adapterSpinner.add("Terror");
        adapterSpinner.add("Aventura");
        adapterSpinner.add("Comédia");
        adapterSpinner.add("Romance");

        btSalvar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String duracao = etDuracao.getText().toString();
                String nome = etNome.getText().toString();
                String genero = spGenero.getSelectedItem().toString();
                // validar
                if(duracao.isEmpty()){
                    etDuracao.setError("Campo obrigatório");
                    etDuracao.requestFocus();
                    return;
                }
                if(nome.isEmpty()){
                    etNome.setError("Campo obrigatório");
                    etNome.requestFocus();
                    return;
                }
                if(spGenero.getSelectedItemPosition() == 0){
                    Toast.makeText(getApplicationContext(),"Selecione o gênero antes de seguir!",Toast.LENGTH_LONG).show();
                    return;
                }

                // voltar para tela anterior
                finish();
            }
        });
    }
}