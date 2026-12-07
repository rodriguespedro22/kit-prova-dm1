package com.example.modeloprovadm1;

import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

// MODELO DE LINHA (ViewHolder): "segura" as Views de UMA linha da lista.
// Liga o Java com o arquivo res/layout/modelo_de_linha.xml
public class ModeloDeLinha extends RecyclerView.ViewHolder {

    public TextView txtNome, txtInfo;

    // layout usado por cada linha
    public static int layout = R.layout.modelo_de_linha;

    public ModeloDeLinha(@NonNull View itemView) {
        super(itemView);
        // vinculação: itemView é a linha inflada
        txtNome = itemView.findViewById(R.id.txtNome);
        txtInfo = itemView.findViewById(R.id.txtInfo);
    }
}
