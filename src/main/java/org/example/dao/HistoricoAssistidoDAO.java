package org.example.dao;

import org.example.model.HistoricoAssistido;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class HistoricoAssistidoDAO extends ConnectionDAO {

    // INSERT
    public boolean inserirHistorico(HistoricoAssistido historico) {
        connectToDb();
        String sql = "INSERT INTO Historico_Assistido (ha_id_filme, ha_id_perfil, data_visualizacao) VALUES (?, ?, ?)";
        try {
            pst = connection.prepareStatement(sql);
            pst.setInt(1, historico.getHaIdFilme());
            pst.setInt(2, historico.getHaIdPerfil());
            pst.setString(3, historico.getDataVisualizacao());
            pst.execute();
            return true;
        } catch (SQLException e) {
            System.out.println("Erro ao inserir histórico: " + e.getMessage());
            return false;
        } finally {
            fecharRecursos();
        }
    }

    // SELECT GERAL
    public List<HistoricoAssistido> listarHistorico() {
        List<HistoricoAssistido> lista = new ArrayList<>();
        connectToDb();
        String sql = "SELECT * FROM Historico_Assistido ORDER BY data_visualizacao DESC";
        try {
            st = connection.createStatement();
            rs = st.executeQuery(sql);
            while (rs.next()) {
                lista.add(new HistoricoAssistido(
                        rs.getInt("ha_id_filme"),
                        rs.getInt("ha_id_perfil"),
                        rs.getString("data_visualizacao")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar histórico: " + e.getMessage());
        } finally {
            fecharRecursos();
        }
        return lista;
    }

    // SELECT COM FILTRO (por ID do perfil)
    public List<HistoricoAssistido> buscarPorPerfil(int idPerfil) {
        List<HistoricoAssistido> lista = new ArrayList<>();
        connectToDb();
        String sql = "SELECT * FROM Historico_Assistido WHERE ha_id_perfil = ?";
        try {
            pst = connection.prepareStatement(sql);
            pst.setInt(1, idPerfil);
            rs = pst.executeQuery();
            while (rs.next()) {
                lista.add(new HistoricoAssistido(
                        rs.getInt("ha_id_filme"),
                        rs.getInt("ha_id_perfil"),
                        rs.getString("data_visualizacao")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Erro ao buscar histórico por perfil: " + e.getMessage());
        } finally {
            fecharRecursos();
        }
        return lista;
    }

    // UPDATE COM FILTRO (por ID do filme e ID do perfil)
    public boolean atualizarDataPorIds(int idFilme, int idPerfil, String novaData) {
        connectToDb();
        String sql = "UPDATE Historico_Assistido SET data_visualizacao = ? WHERE ha_id_filme = ? AND ha_id_perfil = ?";
        try {
            pst = connection.prepareStatement(sql);
            pst.setString(1, novaData);
            pst.setInt(2, idFilme);
            pst.setInt(3, idPerfil);
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erro ao atualizar histórico: " + e.getMessage());
            return false;
        } finally {
            fecharRecursos();
        }
    }

    // UPDATE SEM FILTRO (todos os registros)
    public boolean atualizarDataTodos(String novaData) {
        connectToDb();
        String sql = "UPDATE Historico_Assistido SET data_visualizacao = ?";
        try {
            pst = connection.prepareStatement(sql);
            pst.setString(1, novaData);
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erro ao atualizar todas as datas do histórico: " + e.getMessage());
            return false;
        } finally {
            fecharRecursos();
        }
    }

    // DELETE COM FILTRO OBRIGATÓRIO (por ID do filme e ID do perfil)
    public boolean removerHistorico(int idFilme, int idPerfil) {
        connectToDb();
        String sql = "DELETE FROM Historico_Assistido WHERE ha_id_filme = ? AND ha_id_perfil = ?";
        try {
            pst = connection.prepareStatement(sql);
            pst.setInt(1, idFilme);
            pst.setInt(2, idPerfil);
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erro ao remover histórico: " + e.getMessage());
            return false;
        } finally {
            fecharRecursos();
        }
    }
}
