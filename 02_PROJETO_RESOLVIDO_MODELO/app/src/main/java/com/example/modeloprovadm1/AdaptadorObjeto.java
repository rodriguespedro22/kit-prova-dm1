package com.example.modeloprovadm1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

// ADAPTADOR: pega a lista de objetos (dados) e coloca cada um em uma linha (ModeloDeLinha)
public class AdaptadorObjeto extends RecyclerView.Adapter<ModeloDeLinha> {

    // dados exibidos na lista
    public ArrayList<Flor> dados;

    public AdaptadorObjeto() {
        dados = new ArrayList<>();
    }

    // 1) cria a linha: "infla" o XML do modelo de linha
    @NonNull
    @Override
    public ModeloDeLinha onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(ModeloDeLinha.layout, parent, false);
        ModeloDeLinha holder = new ModeloDeLinha(view);
        return holder;
    }

    // 2) coloca os dados do objeto da posição "position" na linha
    @Override
    public void onBindViewHolder(@NonNull ModeloDeLinha holder, int position) {
        Flor f = dados.get(position);
        // ao menos DUAS informações do objeto na linha
        holder.txtNome.setText(f.nome);
        holder.txtInfo.setText("Cor: " + f.cor + "  |  Descoberta: " + f.anoDescoberta);

        // evento de click na linha -> Toast com uma informação
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(v.getContext(), "Nome: " + f.nome, Toast.LENGTH_SHORT).show();
            }
        });
    }

    // 3) quantos itens a lista tem
    @Override
    public int getItemCount() {
        return dados.size();
    }
}
