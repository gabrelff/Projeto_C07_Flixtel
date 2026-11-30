package org.example.model;

public class Perfil {

    private int idPerfil;
    private int idUsuario;
    private String nomePerfil;
    private String classificacaoIdade;

    // Ler do banco (já temos o id)
    public Perfil(int idPerfil, int idUsuario, String nomePerfil, String classificacaoIdade) {
        this.idPerfil = idPerfil;
        this.idUsuario = idUsuario;
        this.nomePerfil = nomePerfil;
        this.classificacaoIdade = classificacaoIdade;
    }

    // Inserir (o id é gerado pelo AUTO_INCREMENT)
    public Perfil(int idUsuario, String nomePerfil, String classificacaoIdade) {
        this.idUsuario = idUsuario;
        this.nomePerfil = nomePerfil;
        this.classificacaoIdade = classificacaoIdade;
    }

    public int getIdPerfil() {
        return idPerfil;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public String getNomePerfil() {
        return nomePerfil;
    }

    public String getClassificacaoIdade() {
        return classificacaoIdade;
    }
}
