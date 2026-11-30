package org.example.model;

public class HistoricoAssistido {

    private int haIdFilme;
    private int haIdPerfil;
    private String dataVisualizacao;

    public HistoricoAssistido(int haIdFilme, int haIdPerfil, String dataVisualizacao) {
        this.haIdFilme = haIdFilme;
        this.haIdPerfil = haIdPerfil;
        this.dataVisualizacao = dataVisualizacao;
    }

    public int getHaIdFilme() {
        return haIdFilme;
    }

    public int getHaIdPerfil() {
        return haIdPerfil;
    }

    public String getDataVisualizacao() {
        return dataVisualizacao;
    }
}
