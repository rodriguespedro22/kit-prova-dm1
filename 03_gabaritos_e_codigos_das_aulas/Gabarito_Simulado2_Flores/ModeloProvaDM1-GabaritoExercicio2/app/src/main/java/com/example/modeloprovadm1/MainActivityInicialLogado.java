package com.example.modeloprovadm1;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MainActivityInicialLogado extends AppCompatActivity {

    private RecyclerView rvLista;
    private EditText etFiltro;
    private Button btCriarObjeto, btFiltrar;
    // dados
    private ArrayList<Flor> minhasFlores;
    private AdaptadorObjeto adaptador;

    public ArrayList<Flor> criaFlores(){
        minhasFlores = new ArrayList<>();
        Flor f = new Flor();
        f.id = 1;
        f.anoDescoberta = 1880;
        f.cor = "Azul";
        f.nome = "Tulipa Azul";
        minhasFlores.add(f);

        f = new Flor();
        f.id = 2;
        f.anoDescoberta = 1120;
        f.cor = "Verde";
        f.nome = "Trevo de 4 folhas";
        minhasFlores.add(f);

        f = new Flor();
        f.id = 3;
        f.anoDescoberta = 1983;
        f.cor = "Amarela";
        f.nome = "Girasol";
        minhasFlores.add(f);

        f = new Flor();
        f.id = 4;
        f.anoDescoberta = 2000;
        f.cor = "Magenta";
        f.nome = "Tulipa Magenta";
        minhasFlores.add(f);

        return minhasFlores;
    }
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main_inicial_logado);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        // vinculações
        rvLista = findViewById(R.id.rvLista);
        etFiltro = findViewById(R.id.etFilter);
        btCriarObjeto = findViewById(R.id.btAdd);
        btFiltrar = findViewById(R.id.btFiltrar);
        // faça o resto        criaFilmes();
        criaFlores();
        // configurar adaptador
        adaptador = new AdaptadorObjeto();
        adaptador.dados.addAll(minhasFlores);
        rvLista.setLayoutManager(new LinearLayoutManager(getApplicationContext()));
        rvLista.setAdapter(adaptador);

        // evento filtrar
        btFiltrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ArrayList<Flor> filtrados = new ArrayList<>();
                String filtro = etFiltro.getText().toString();
                for (Flor f : minhasFlores){
                    if(f.nome.toLowerCase().contains(filtro.toLowerCase())){
                        filtrados.add(f);
                    }
                }
                adaptador.dados.clear();
                adaptador.dados.addAll(filtrados);
                adaptador.notifyDataSetChanged();
            }
        });
    }

    public void AbrirForm(View v){
        Intent it = new Intent(getApplicationContext(), MainActivityFormulario.class);
        startActivity(it);
    }

    public void Sair(View v){
        SharedPreferences preferences = getSharedPreferences("sessao",MODE_PRIVATE);
        SharedPreferences.Editor edit = preferences.edit();
        edit.clear();
        edit.apply();

        finish();
    }

}