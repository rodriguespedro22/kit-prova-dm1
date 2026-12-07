package br.edu.ifsul.dmi.appbsicatsidm1;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.room.Room;

import java.util.ArrayList;

public class MainActivityInicial extends AppCompatActivity {

    // componentes para o RecyclerView de Categorias
    public RecyclerView rvCategorias;
    public AdaptadorCategorias adaptadorCategorias;

    // componentes para o RecyclerView de Contatos
    public RecyclerView rvContatos;
    public AdaptadorConvitesInicial adaptadorConvitesInicial;

    private ArrayList<Convite> convites;

    // objeto para interagir com a cache interna
    public ConviteDAO conviteDAO = null;

    public ArrayList<Convite> carregaConvites(){
        convites = new ArrayList<>();

        Convite c1 = new Convite();
        //c1.id = 1;
        c1.categoria = Categorias.CAT_ANIVERSARIO;
        c1.data = "23/11/2027";
        c1.texto = "Te convido para esse X :-)";
        c1.destinatario = "Adelson Ribeiro";
        convites.add(c1);
        conviteDAO.inserir(c1);

        c1 = new Convite();
        //c1.id = 2;
        c1.categoria = Categorias.CAT_FESTA;
        c1.data = "02/01/2027";
        c1.texto = "Te convido para esse X :-)";
        c1.destinatario = "Joelson Borba";
        convites.add(c1);
        conviteDAO.inserir(c1);

        c1 = new Convite();
        //c1.id = 3;
        c1.categoria = Categorias.CAT_CONGRESSO;
        c1.data = "02/10/2028";
        c1.texto = "Te convido para esse X :-)";
        c1.destinatario = "João Furtato";
        convites.add(c1);
        conviteDAO.inserir(c1);

        c1 = new Convite();
        //c1.id = 4;
        c1.categoria = Categorias.CAT_CASAMENTO;
        c1.data = "02/12/2026";
        c1.texto = "Te convido para esse X :-)";
        c1.destinatario = "Rayane Borba";
        convites.add(c1);
        conviteDAO.inserir(c1);

        return new ArrayList<>(conviteDAO.listarTodos());
    }


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main_inicial);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        BaseDeDadosDaApp db = Room.databaseBuilder(
                getApplicationContext(),
                BaseDeDadosDaApp.class,
                "aula_android").allowMainThreadQueries().build();
        // pegar DAO
        conviteDAO = db.conviteDao();

        // para Recyclerview de categorias
        rvCategorias = findViewById(R.id.recyclerView);
        rvCategorias.setLayoutManager(new LinearLayoutManager(getApplicationContext(),
                LinearLayoutManager.HORIZONTAL, false));
        adaptadorCategorias = new AdaptadorCategorias();
        adaptadorCategorias.dados.addAll(Categorias.getAll());
        rvCategorias.setAdapter(adaptadorCategorias);


        // configurar RecyclerView de Contatos
        rvContatos = findViewById(R.id.recyclerView2);
        rvContatos.setLayoutManager(new LinearLayoutManager(getApplicationContext()));
        adaptadorConvitesInicial = new AdaptadorConvitesInicial();
        adaptadorConvitesInicial.dados.addAll(carregaConvites());
        //adaptadorConvitesInicial.dados.addAll(conviteDAO.listarTodos());
        rvContatos.setAdapter(adaptadorConvitesInicial);

        adaptadorCategorias.eventoClick = new OnClickCustomizavel() {
            @Override
            public void onClick(String categoria) {
                convites = carregaConvites();
                // filtra
                ArrayList<Convite> convFiltrado = new ArrayList<>();
                for (int i= 0; i < convites.size(); i++){
                    if(convites.get(i).categoria.equals(categoria)){
                        convFiltrado.add(convites.get(i));
                    }
                }
                // add os filtrados
                adaptadorConvitesInicial.dados.clear();
                adaptadorConvitesInicial.dados.addAll(convFiltrado);
                adaptadorConvitesInicial.notifyDataSetChanged();
            }
        };
    }
}










