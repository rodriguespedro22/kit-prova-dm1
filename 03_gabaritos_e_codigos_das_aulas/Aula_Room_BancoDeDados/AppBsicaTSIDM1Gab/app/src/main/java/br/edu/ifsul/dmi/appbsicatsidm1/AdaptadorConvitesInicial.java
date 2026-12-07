package br.edu.ifsul.dmi.appbsicatsidm1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class AdaptadorConvitesInicial extends RecyclerView.Adapter<ModeloDeLinhaConvitesPaginaInicial> {
    public ArrayList<Convite> dados;
    public AdaptadorConvitesInicial(){
        dados = new ArrayList<>();
    }
    @NonNull
    @Override
    public ModeloDeLinhaConvitesPaginaInicial onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(ModeloDeLinhaConvitesPaginaInicial.layout,parent,false);
        ModeloDeLinhaConvitesPaginaInicial holder = new ModeloDeLinhaConvitesPaginaInicial(view);
        return holder;
    }

    @Override
    public void onBindViewHolder(@NonNull ModeloDeLinhaConvitesPaginaInicial holder, int position) {
        // dado atual
        Convite c = dados.get(position);
        holder.tvDestinatario.setText(c.destinatario);
        holder.tvData.setText(c.data);
    }

    @Override
    public int getItemCount() {
        return dados.size();
    }
}
