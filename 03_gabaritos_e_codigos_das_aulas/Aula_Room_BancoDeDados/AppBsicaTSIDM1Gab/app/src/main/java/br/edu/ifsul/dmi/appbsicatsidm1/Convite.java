package br.edu.ifsul.dmi.appbsicatsidm1;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
@Entity
public class Convite {
    @PrimaryKey(autoGenerate = true)
    public Integer id;// id
    @ColumnInfo(name = "destinatario")
    public String destinatario;// destinatario
    public String data;// data
    public String texto;// texto
    public String categoria;// categoria
    public String imagem;// imagem
}
