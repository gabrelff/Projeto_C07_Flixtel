package org.example.dao;

import org.example.model.Assinatura;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AssinaturaDAO extends ConnectionDAO {

    // INSERT
    public boolean inserirAssinatura(Assinatura assinatura) {
        connectToDb();
        String sql = "INSERT INTO Assinaturas (tipo_plano, valor_mensalidade, data_vencimento, status_ativo, id_usuario_assinatura) VALUES (?, ?, ?, ?, ?)";
        try {
            pst = connection.prepareStatement(sql);
            pst.setString(1, assinatura.getTipoPlano());
            pst.setDouble(2, assinatura.getValorMensalidade());
            pst.setString(3, assinatura.getDataVencimento());
            pst.setBoolean(4, assinatura.isStatusAtivo());
            pst.setInt(5, assinatura.getIdUsuarioAssinatura());
            pst.execute();
            return true;
        } catch (SQLException e) {
            System.out.println("Erro ao inserir assinatura: " + e.getMessage());
            return false;
        } finally {
            fecharRecursos();
        }
    }

    // SELECT GERAL
    public List<Assinatura> listarAssinaturas() {
        List<Assinatura> assinaturas = new ArrayList<>();
        connectToDb();
        String sql = "SELECT * FROM Assinaturas ORDER BY id_assinatura";
        try {
            st = connection.createStatement();
            rs = st.executeQuery(sql);
            while (rs.next()) {
                assinaturas.add(new Assinatura(
                        rs.getInt("id_assinatura"),
                        rs.getString("tipo_plano"),
                        rs.getDouble("valor_mensalidade"),
                        rs.getString("data_vencimento"),
                        rs.getBoolean("status_ativo"),
                        rs.getInt("id_usuario_assinatura")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar assinaturas: " + e.getMessage());
        } finally {
            fecharRecursos();
        }
        return assinaturas;
    }

    // SELECT COM FILTRO (por tipo de plano)
    public List<Assinatura> buscarPorPlano(String tipoPlano) {
        List<Assinatura> assinaturas = new ArrayList<>();
        connectToDb();
        String sql = "SELECT * FROM Assinaturas WHERE tipo_plano = ?";
        try {
            pst = connection.prepareStatement(sql);
            pst.setString(1, tipoPlano);
            rs = pst.executeQuery();
            while (rs.next()) {
                assinaturas.add(new Assinatura(
                        rs.getInt("id_assinatura"),
                        rs.getString("tipo_plano"),
                        rs.getDouble("valor_mensalidade"),
                        rs.getString("data_vencimento"),
                        rs.getBoolean("status_ativo"),
                        rs.getInt("id_usuario_assinatura")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Erro ao buscar assinatura por plano: " + e.getMessage());
        } finally {
            fecharRecursos();
        }
        return assinaturas;
    }

    // UPDATE COM FILTRO (por ID)
    public boolean atualizarPlanoPorId(int idAssinatura, String novoPlano, double novoValor) {
        connectToDb();
        String sql = "UPDATE Assinaturas SET tipo_plano = ?, valor_mensalidade = ? WHERE id_assinatura = ?";
        try {
            pst = connection.prepareStatement(sql);
            pst.setString(1, novoPlano);
            pst.setDouble(2, novoValor);
            pst.setInt(3, idAssinatura);
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erro ao atualizar assinatura: " + e.getMessage());
            return false;
        } finally {
            fecharRecursos();
        }
    }

    // UPDATE SEM FILTRO (todos os registros)
    public boolean atualizarStatusTodas(boolean novoStatus) {
        connectToDb();
        String sql = "UPDATE Assinaturas SET status_ativo = ?";
        try {
            pst = connection.prepareStatement(sql);
            pst.setBoolean(1, novoStatus);
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erro ao atualizar status de todas as assinaturas: " + e.getMessage());
            return false;
        } finally {
            fecharRecursos();
        }
    }

    // DELETE COM FILTRO OBRIGATÓRIO (por ID)
    public boolean removerAssinatura(int idAssinatura) {
        connectToDb();
        String sql = "DELETE FROM Assinaturas WHERE id_assinatura = ?";
        try {
            pst = connection.prepareStatement(sql);
            pst.setInt(1, idAssinatura);
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erro ao remover assinatura: " + e.getMessage());
            return false;
        } finally {
            fecharRecursos();
        }
    }
}
