package org.example.model;

public class Assinatura {

    private int idAssinatura;
    private String tipoPlano;
    private double valorMensalidade;
    private String dataVencimento;
    private boolean statusAtivo;
    private int idUsuarioAssinatura;

    // Ler do banco (já temos o id)
    public Assinatura(int idAssinatura, String tipoPlano, double valorMensalidade, String dataVencimento, boolean statusAtivo, int idUsuarioAssinatura) {
        this.idAssinatura = idAssinatura;
        this.tipoPlano = tipoPlano;
        this.valorMensalidade = valorMensalidade;
        this.dataVencimento = dataVencimento;
        this.statusAtivo = statusAtivo;
        this.idUsuarioAssinatura = idUsuarioAssinatura;
    }

    // Inserir (o id é gerado pelo AUTO_INCREMENT)
    public Assinatura(String tipoPlano, double valorMensalidade, String dataVencimento, boolean statusAtivo, int idUsuarioAssinatura) {
        this.tipoPlano = tipoPlano;
        this.valorMensalidade = valorMensalidade;
        this.dataVencimento = dataVencimento;
        this.statusAtivo = statusAtivo;
        this.idUsuarioAssinatura = idUsuarioAssinatura;
    }

    public int getIdAssinatura() {
        return idAssinatura;
    }

    public String getTipoPlano() {
        return tipoPlano;
    }

    public double getValorMensalidade() {
        return valorMensalidade;
    }

    public String getDataVencimento() {
        return dataVencimento;
    }

    public boolean isStatusAtivo() {
        return statusAtivo;
    }

    public int getIdUsuarioAssinatura() {
        return idUsuarioAssinatura;
    }
}
