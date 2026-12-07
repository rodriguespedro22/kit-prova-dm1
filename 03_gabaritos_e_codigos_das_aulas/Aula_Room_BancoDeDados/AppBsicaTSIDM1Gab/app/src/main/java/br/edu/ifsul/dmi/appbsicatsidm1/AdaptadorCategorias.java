package br.edu.ifsul.dmi.appbsicatsidm1;

import android.annotation.SuppressLint;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class AdaptadorCategorias extends RecyclerView.Adapter<ModeloDeLinhaCategoria> {

    public ArrayList<String> dados;

    public AdaptadorCategorias(){
       dados=new ArrayList<>();
    }

    public OnClickCustomizavel eventoClick = null;

    @NonNull
    @Override
    public ModeloDeLinhaCategoria onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ModeloDeLinhaCategoria holder = new ModeloDeLinhaCategoria(
                LayoutInflater.from(parent.getContext())
                        .inflate(R.layout.modelo_de_linha_categoria,parent,false)
        );
        return holder;
    }

    @SuppressLint("ResourceAsColor")
    @Override
    public void onBindViewHolder(@NonNull ModeloDeLinhaCategoria holder, int position) {
        String dado = dados.get(position);
        holder.tvCategoria.setText(dado);
        holder.cvCaixa.setCardBackgroundColor(Color.parseColor("#EEEEEE"));
        //holder.cvCaixa.setCardBackgroundColor(R.color.cinzachip);
        if (eventoClick != null){
            holder.itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    eventoClick.onClick(dado);
                }
            });
        }
    }

    @Override
    public int getItemCount() {
        return dados.size();
    }
}
