package org.example.model;

public class Elenco {

    private int elencoIdAtor;
    private int elencoIdFilme;
    private String nomePersonagem;

    public Elenco(int elencoIdAtor, int elencoIdFilme, String nomePersonagem) {
        this.elencoIdAtor = elencoIdAtor;
        this.elencoIdFilme = elencoIdFilme;
        this.nomePersonagem = nomePersonagem;
    }

    public int getElencoIdAtor() {
        return elencoIdAtor;
    }

    public int getElencoIdFilme() {
        return elencoIdFilme;
    }

    public String getNomePersonagem() {
        return nomePersonagem;
    }
}
