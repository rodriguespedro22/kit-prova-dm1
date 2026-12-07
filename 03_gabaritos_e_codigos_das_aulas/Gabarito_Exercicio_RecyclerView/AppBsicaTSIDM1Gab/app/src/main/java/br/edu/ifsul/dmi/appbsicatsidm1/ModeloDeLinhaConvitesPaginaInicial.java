package br.edu.ifsul.dmi.appbsicatsidm1;

import android.view.View;
import android.widget.TextView;


import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;


public class ModeloDeLinhaConvitesPaginaInicial extends RecyclerView.ViewHolder {


    public TextView tvDestinatario;
    public TextView tvData;
    // Layout relacionado
    public static int layout = R.layout.modelo_de_linha_convite_inicial;


    public ModeloDeLinhaConvitesPaginaInicial(@NonNull View itemView) {
        super(itemView);
        tvDestinatario = itemView.findViewById(R.id.textViewDestinatario);
        tvData = itemView.findViewById(R.id.textViewData);
    }
}
