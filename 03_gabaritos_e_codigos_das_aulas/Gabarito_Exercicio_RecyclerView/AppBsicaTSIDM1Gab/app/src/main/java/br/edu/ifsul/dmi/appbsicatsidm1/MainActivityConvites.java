package br.edu.ifsul.dmi.appbsicatsidm1;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MainActivityConvites extends AppCompatActivity {

    // componentes para o RecyclerView de Contatos
    public RecyclerView rvConvites;
    public AdaptadorConvites adaptadorConvites;
    private ArrayList<Convite> convites;

    public EditText etFiltro;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main_convites);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        // configurar RecyclerView de Contatos
        rvConvites = findViewById(R.id.rvConvites);
        rvConvites.setLayoutManager(new LinearLayoutManager(getApplicationContext()));
        adaptadorConvites = new AdaptadorConvites();
        adaptadorConvites.dados.addAll(carregaConvites());
        rvConvites.setAdapter(adaptadorConvites);
        // filtro de dados
        etFiltro = findViewById(R.id.etSearch);
        // adicionar evento de escuta de texto
        etFiltro.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {

            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                String query = s.toString();

                if(query.length() > 2){
                    // filtra
                    ArrayList<Convite> convFiltrado = new ArrayList<>();
                    for (int i= 0; i < convites.size(); i++){
                        if(convites.get(i).destinatario.contains(query)){
                            convFiltrado.add(convites.get(i));
                        }
                    }
                    // add os filtrados
                    adaptadorConvites.dados.clear();
                    adaptadorConvites.dados.addAll(convFiltrado);
                    adaptadorConvites.notifyDataSetChanged();
                } else {
                    adaptadorConvites.dados.clear();
                    adaptadorConvites.dados.addAll(convites);
                    adaptadorConvites.notifyDataSetChanged();
                }
            }
        });

    }



    public ArrayList<Convite> carregaConvites(){
        convites = new ArrayList<>();

        Convite c1 = new Convite();
        c1.id = 1;
        c1.categoria = Categorias.CAT_ANIVERSARIO;
        c1.data = "23/11/2027";
        c1.texto = "Te convido para esse X :-)";
        c1.destinatario = "Adelson Ribeiro";
        convites.add(c1);

        c1 = new Convite();
        c1.id = 2;
        c1.categoria = Categorias.CAT_FESTA;
        c1.data = "02/01/2027";
        c1.texto = "Te convido para esse X :-)";
        c1.destinatario = "Joelson Borba";
        convites.add(c1);

        c1 = new Convite();
        c1.id = 3;
        c1.categoria = Categorias.CAT_CONGRESSO;
        c1.data = "02/10/2028";
        c1.texto = "Te convido para esse X :-)";
        c1.destinatario = "João Furtato";
        convites.add(c1);

        c1 = new Convite();
        c1.id = 4;
        c1.categoria = Categorias.CAT_CASAMENTO;
        c1.data = "02/12/2026";
        c1.texto = "Te convido para esse X :-)";
        c1.destinatario = "Rayane Borba";
        convites.add(c1);

        return convites;
    }
}