package br.edu.ifsul.dmi.appbsicatsidm1;

import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

public class ModeloDeLinhaConvite extends RecyclerView.ViewHolder {

    public TextView tvDestinatario;
    public TextView tvData;
    public CardView cvCor;
    // Layout relacionado
    public static int layout = R.layout.modelo_de_linha_convite;

    public ModeloDeLinhaConvite(@NonNull View itemView) {
        super(itemView);
        tvDestinatario = itemView.findViewById(R.id.textViewDestinatario);
        tvData = itemView.findViewById(R.id.textViewData);
        cvCor = itemView.findViewById(R.id.cvCor);
    }
}