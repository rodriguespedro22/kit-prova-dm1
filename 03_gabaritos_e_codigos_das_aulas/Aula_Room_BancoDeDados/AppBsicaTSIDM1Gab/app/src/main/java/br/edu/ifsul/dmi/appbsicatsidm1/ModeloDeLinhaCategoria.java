package br.edu.ifsul.dmi.appbsicatsidm1;

import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

public class ModeloDeLinhaCategoria extends RecyclerView.ViewHolder {
    public TextView tvCategoria;
    public CardView cvCaixa;
    public int layout;

    public ModeloDeLinhaCategoria(@NonNull View itemView) {
        super(itemView);
        tvCategoria = itemView.findViewById(R.id.textViewCat);
        cvCaixa = itemView.findViewById(R.id.cardView);
        layout = R.layout.modelo_de_linha_categoria;
    }
}
