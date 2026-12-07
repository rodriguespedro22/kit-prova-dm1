package com.example.modeloprovadm1;

import java.io.Serializable;

// CLASSE DO OBJETO (na prova, troque pela classe pedida: copie os atributos do enunciado)
// "implements Serializable" permite mandar o objeto inteiro por Intent (putExtra) se quiser.
public class Flor implements Serializable {
    public int id;
    public String nome;
    public int anoDescoberta;
    // cor deve ser selecionado por um Spinner
    public String cor;
}
