package br.edu.ifsul.dmi.appbsicatsidm1;

import java.util.ArrayList;

public class Categorias {
    public static final String CAT_ANIVERSARIO = "Aniversário";
    public static final String CAT_CASAMENTO = "Casamento";
    public static final String CAT_FESTA = "Festa";
    public static final String CAT_CONGRESSO = "Congresso";
    public static ArrayList<String> getAll(){
        ArrayList<String> dados = new ArrayList<>();
        dados.add(CAT_ANIVERSARIO);
        dados.add(CAT_CASAMENTO);
        dados.add(CAT_CONGRESSO);
        dados.add(CAT_FESTA);
        return dados;
    }
}
