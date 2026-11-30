package org.example.model;

public class Filme {

    private int idFilme;
    private String titulo;
    private int duracaoMinutos;
    private int anoLancamento;
    private String sinopse;
    private String classificacaoIdade;

    // Ler do banco (já temos o id)
    public Filme(int idFilme, String titulo, int duracaoMinutos, int anoLancamento, String sinopse, String classificacaoIdade) {
        this.idFilme = idFilme;
        this.titulo = titulo;
        this.duracaoMinutos = duracaoMinutos;
        this.anoLancamento = anoLancamento;
        this.sinopse = sinopse;
        this.classificacaoIdade = classificacaoIdade;
    }

    // Inserir (o id é gerado pelo AUTO_INCREMENT)
    public Filme(String titulo, int duracaoMinutos, int anoLancamento, String sinopse, String classificacaoIdade) {
        this.titulo = titulo;
        this.duracaoMinutos = duracaoMinutos;
        this.anoLancamento = anoLancamento;
        this.sinopse = sinopse;
        this.classificacaoIdade = classificacaoIdade;
    }

    public int getIdFilme() {
        return idFilme;
    }

    public String getTitulo() {
        return titulo;
    }

    public int getDuracaoMinutos() {
        return duracaoMinutos;
    }

    public int getAnoLancamento() {
        return anoLancamento;
    }

    public String getSinopse() {
        return sinopse;
    }

    public String getClassificacaoIdade() {
        return classificacaoIdade;
    }
}
