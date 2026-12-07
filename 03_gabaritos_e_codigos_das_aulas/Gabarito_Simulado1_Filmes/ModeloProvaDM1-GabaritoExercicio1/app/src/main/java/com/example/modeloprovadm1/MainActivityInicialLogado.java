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

import java.io.IOError;
import java.util.ArrayList;

public class MainActivityInicialLogado extends AppCompatActivity {

    private RecyclerView rvLista;
    private EditText etFiltro;
    private Button btCriarObjeto, btFiltrar;
    // dados
    private ArrayList<Filme> meusFilmes;
    private AdaptadorObjeto adaptador;

    public ArrayList<Filme> criaFilmes(){
        meusFilmes = new ArrayList<>();
        Filme f = new Filme();
        f.id = 1;
        f.duracao = 180;
        f.genero = "Terror";
        f.nome = "A casa do medo";
        meusFilmes.add(f);

        f = new Filme();
        f.id = 2;
        f.duracao = 120;
        f.genero = "Terror";
        f.nome = "A Ilha";
        meusFilmes.add(f);

        f = new Filme();
        f.id = 3;
        f.duracao = 83;
        f.genero = "Comédia";
        f.nome = "Casamento Grego";
        meusFilmes.add(f);

        f = new Filme();
        f.id = 4;
        f.duracao = 200;
        f.genero = "Aventura";
        f.nome = "Senhor dos Anéis: vol1";
        meusFilmes.add(f);

        return meusFilmes;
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
        // faça o resto
        criaFilmes();
        // configurar adaptador
        adaptador = new AdaptadorObjeto();
        adaptador.dados.addAll(meusFilmes);
        rvLista.setLayoutManager(new LinearLayoutManager(getApplicationContext()));
        rvLista.setAdapter(adaptador);
        // evento filtrar
        btFiltrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ArrayList<Filme> filtrados = new ArrayList<>();
                String filtro = etFiltro.getText().toString();
                for (Filme f : meusFilmes){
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

    public void AbrirTelaCadastro(View v){
        Intent it = new Intent(getApplicationContext(), MainActivityCadastrarObjeto.class);
        startActivity(it);
    }


    public void AbrirTelaUsuario(View v){
        Intent it = new Intent(getApplicationContext(), MainActivityPerfilUsuario.class);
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