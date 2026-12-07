package br.edu.ifsul.dmi.appbsicatsidm1;

import java.util.ArrayList;
import java.util.HashMap;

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

    public static HashMap<String,String> getCores(){
        HashMap<String,String> cores = new HashMap<>();
        cores.put(CAT_ANIVERSARIO,"#B04631");
        cores.put(CAT_CASAMENTO,"#318EB0");
        cores.put(CAT_CONGRESSO,"#31B042");
        cores.put(CAT_FESTA,"#A5B031");

        return cores;
    }
}
