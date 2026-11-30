package org.example.model;

public class Ator {

    private int idAtor;
    private String nomeArtistico;
    private String nacionalidade;
    private String dataNascimento;

    // Ler do banco (já temos o id)
    public Ator(int idAtor, String nomeArtistico, String nacionalidade, String dataNascimento) {
        this.idAtor = idAtor;
        this.nomeArtistico = nomeArtistico;
        this.nacionalidade = nacionalidade;
        this.dataNascimento = dataNascimento;
    }

    // Inserir (o id é gerado pelo AUTO_INCREMENT)
    public Ator(String nomeArtistico, String nacionalidade, String dataNascimento) {
        this.nomeArtistico = nomeArtistico;
        this.nacionalidade = nacionalidade;
        this.dataNascimento = dataNascimento;
    }

    public int getIdAtor() {
        return idAtor;
    }

    public String getNomeArtistico() {
        return nomeArtistico;
    }

    public String getNacionalidade() {
        return nacionalidade;
    }

    public String getDataNascimento() {
        return dataNascimento;
    }
}
