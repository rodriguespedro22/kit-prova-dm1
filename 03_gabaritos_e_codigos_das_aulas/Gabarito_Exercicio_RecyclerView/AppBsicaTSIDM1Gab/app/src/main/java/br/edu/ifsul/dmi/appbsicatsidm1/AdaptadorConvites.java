package br.edu.ifsul.dmi.appbsicatsidm1;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class AdaptadorConvites extends RecyclerView.Adapter<ModeloDeLinhaConvite>{
    public ArrayList<Convite> dados;
    public Context context;
    public AdaptadorConvites(){
        dados = new ArrayList<>();
    }
    @NonNull
    @Override
    public ModeloDeLinhaConvite onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        context = parent.getContext();
        View view = LayoutInflater.from(parent.getContext()).inflate(ModeloDeLinhaConvite.layout,parent,false);
        ModeloDeLinhaConvite holder = new ModeloDeLinhaConvite(view);
        return holder;
    }

    @Override
    public void onBindViewHolder(@NonNull ModeloDeLinhaConvite holder, int position) {
        // dado atual
        Convite c = dados.get(position);
        holder.tvDestinatario.setText(c.destinatario);
        holder.tvData.setText(c.data);
        // adicionar cores
        String cor = Categorias.getCores().get(c.categoria);
        holder.cvCor.setCardBackgroundColor(Color.parseColor(cor));
    }

    @Override
    public int getItemCount() {
        return dados.size();
    }
}
