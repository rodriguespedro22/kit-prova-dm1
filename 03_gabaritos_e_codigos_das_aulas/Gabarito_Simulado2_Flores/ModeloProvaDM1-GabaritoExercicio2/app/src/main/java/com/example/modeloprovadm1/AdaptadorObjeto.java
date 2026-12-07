package com.example.modeloprovadm1;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class AdaptadorObjeto extends RecyclerView.Adapter<ModeloDeLinha> {

    public ArrayList<Flor> dados;
    public AdaptadorObjeto(){dados=new ArrayList<>();}
    Context c;
    @NonNull
    @Override
    public ModeloDeLinha onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
         c = parent.getContext();
        View inflate = LayoutInflater.from(c).inflate(ModeloDeLinha.layout,parent,false);
        ModeloDeLinha holder = new ModeloDeLinha(inflate);

        return holder;
    }

    @Override
    public void onBindViewHolder(@NonNull ModeloDeLinha holder, int position) {
        Flor f = dados.get(position);
        holder.txtCategoria.setText(f.cor);
        holder.txtNome.setText(f.nome);
        // evento click na linha
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(v.getContext(), "Nome: "+f.nome,Toast.LENGTH_SHORT).show();
                //Toast.makeText(c,"Nome: "+f.nome,Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public int getItemCount() {
        return dados.size();
    }
}
