package com.example.modeloprovadm1;

import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class ModeloDeLinha extends RecyclerView.ViewHolder {

    public TextView txtNome, txtCategoria;

    public static int layout = R.layout.modelo_de_linha;

    public ModeloDeLinha(@NonNull View itemView) {
        super(itemView);
        //
        txtCategoria = itemView.findViewById(R.id.txtCategoria);
        txtNome = itemView.findViewById(R.id.txtNome);
    }
}
