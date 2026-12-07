package com.example.modeloprovadm1;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class AdaptadorObjeto extends RecyclerView.Adapter<ModeloDeLinha> {

    public ArrayList<Filme> dados;
    public AdaptadorObjeto (){dados=new ArrayList<>();}

    @NonNull
    @Override
    public ModeloDeLinha onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        Context c = parent.getContext();
        View inflate = LayoutInflater.from(c).inflate(ModeloDeLinha.layout,parent,false);
        ModeloDeLinha holder = new ModeloDeLinha(inflate);

        return holder;
    }

    @Override
    public void onBindViewHolder(@NonNull ModeloDeLinha holder, int position) {
        Filme f = dados.get(position);
        holder.txtCategoria.setText(f.genero);
        holder.txtNome.setText(f.nome);
    }

    @Override
    public int getItemCount() {
        return dados.size();
    }
}
