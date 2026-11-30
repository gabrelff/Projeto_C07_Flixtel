package org.example.model;

public class Usuario {

    private int idUsuario;
    private String nomeCompleto;
    private String email;
    private String senha;
    private String dataCadastro;

    // Ler do banco (já temos o id)
    public Usuario(int idUsuario, String nomeCompleto, String email, String senha, String dataCadastro) {
        this.idUsuario = idUsuario;
        this.nomeCompleto = nomeCompleto;
        this.email = email;
        this.senha = senha;
        this.dataCadastro = dataCadastro;
    }

    // Inserir (o id é gerado pelo AUTO_INCREMENT)
    public Usuario(String nomeCompleto, String email, String senha, String dataCadastro) {
        this.nomeCompleto = nomeCompleto;
        this.email = email;
        this.senha = senha;
        this.dataCadastro = dataCadastro;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public String getNomeCompleto() {
        return nomeCompleto;
    }

    public String getEmail() {
        return email;
    }

    public String getSenha() {
        return senha;
    }

    public String getDataCadastro() {
        return dataCadastro;
    }
}
