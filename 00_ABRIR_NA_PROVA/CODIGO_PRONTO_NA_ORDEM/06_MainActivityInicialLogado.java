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

    // cria ao menos 4 objetos de exemplo
    public ArrayList<Flor> criaFlores() {
        minhasFlores = new ArrayList<>();
        Flor f = new Flor();
        f.id = 1;
        f.nome = "Tulipa Azul";
        f.anoDescoberta = 1880;
        f.cor = "Azul";
        minhasFlores.add(f);

        f = new Flor();
        f.id = 2;
        f.nome = "Trevo de 4 folhas";
        f.anoDescoberta = 1120;
        f.cor = "Verde";
        minhasFlores.add(f);

        f = new Flor();
        f.id = 3;
        f.nome = "Girassol";
        f.anoDescoberta = 1983;
        f.cor = "Amarela";
        minhasFlores.add(f);

        f = new Flor();
        f.id = 4;
        f.nome = "Rosa";
        f.anoDescoberta = 1753;
        f.cor = "Vermelha";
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

        // dados + adaptador + RecyclerView
        criaFlores();
        adaptador = new AdaptadorObjeto();
        adaptador.dados.addAll(minhasFlores);
        rvLista.setLayoutManager(new LinearLayoutManager(getApplicationContext()));
        rvLista.setAdapter(adaptador);

        // FILTRO: percorre a lista e guarda só quem contém o texto (nome OU cor)
        btFiltrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ArrayList<Flor> filtrados = new ArrayList<>();
                String filtro = etFiltro.getText().toString().toLowerCase();
                for (Flor f : minhasFlores) {
                    if (f.nome.toLowerCase().contains(filtro)
                            || f.cor.toLowerCase().contains(filtro)) {
                        filtrados.add(f);
                    }
                }
                adaptador.dados.clear();
                adaptador.dados.addAll(filtrados);
                adaptador.notifyDataSetChanged(); // avisa a lista que mudou
            }
        });

        // abrir tela de cadastro
        btCriarObjeto.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent it = new Intent(getApplicationContext(), MainActivityCadastrarObjeto.class);
                startActivity(it);
            }
        });
    }

    // ligado no XML: android:onClick="AbrirPerfil"
    public void AbrirPerfil(View v) {
        Intent it = new Intent(getApplicationContext(), MainActivityPerfilUsuario.class);
        startActivity(it);
    }

    // SAIR (deslogar): apaga TUDO que foi salvo e volta para a tela inicial
    public void Sair(View v) {
        SharedPreferences preferences = getSharedPreferences("sessao", MODE_PRIVATE);
        SharedPreferences.Editor edit = preferences.edit();
        edit.clear();
        edit.apply();

        Intent it = new Intent(getApplicationContext(), MainActivity.class);
        it.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(it);
        finish();
    }
}
