package br.edu.ifsul.dmi.appbsicatsidm1;

import java.util.ArrayList;

public class Categorias {

    public static final String ANIVERSARIO = "Aniversário";
    public static final String CASAMENTO = "Casamento";
    public static final String ALMOCO = "Almoço";
    public static final String FESTA = "Festa";

    public static ArrayList<String> getCategorias(){
        ArrayList<String> dados = new ArrayList<>();
        dados.add(ANIVERSARIO);
        dados.add(CASAMENTO);
        dados.add(ALMOCO);
        dados.add(FESTA);
        return dados;
    }
}
