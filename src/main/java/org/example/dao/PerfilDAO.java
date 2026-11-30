package org.example.dao;

import org.example.model.Perfil;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PerfilDAO extends ConnectionDAO {

    // INSERT
    public boolean inserirPerfil(Perfil perfil) {
        connectToDb();
        String sql = "INSERT INTO Perfil (id_usuario, nome_perfil, classificacao_idade) VALUES (?, ?, ?)";
        try {
            pst = connection.prepareStatement(sql);
            pst.setInt(1, perfil.getIdUsuario());
            pst.setString(2, perfil.getNomePerfil());
            pst.setString(3, perfil.getClassificacaoIdade());
            pst.execute();
            return true;
        } catch (SQLException e) {
            System.out.println("Erro ao inserir perfil: " + e.getMessage());
            return false;
        } finally {
            fecharRecursos();
        }
    }

    // SELECT GERAL
    public List<Perfil> listarPerfis() {
        List<Perfil> perfis = new ArrayList<>();
        connectToDb();
        String sql = "SELECT * FROM Perfil ORDER BY id_perfil";
        try {
            st = connection.createStatement();
            rs = st.executeQuery(sql);
            while (rs.next()) {
                perfis.add(new Perfil(
                        rs.getInt("id_perfil"),
                        rs.getInt("id_usuario"),
                        rs.getString("nome_perfil"),
                        rs.getString("classificacao_idade")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar perfis: " + e.getMessage());
        } finally {
            fecharRecursos();
        }
        return perfis;
    }

    // SELECT COM FILTRO (por classificação de idade)
    public List<Perfil> buscarPorClassificacao(String classificacao) {
        List<Perfil> perfis = new ArrayList<>();
        connectToDb();
        String sql = "SELECT * FROM Perfil WHERE classificacao_idade = ?";
        try {
            pst = connection.prepareStatement(sql);
            pst.setString(1, classificacao);
            rs = pst.executeQuery();
            while (rs.next()) {
                perfis.add(new Perfil(
                        rs.getInt("id_perfil"),
                        rs.getInt("id_usuario"),
                        rs.getString("nome_perfil"),
                        rs.getString("classificacao_idade")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Erro ao buscar perfil por classificação: " + e.getMessage());
        } finally {
            fecharRecursos();
        }
        return perfis;
    }

    // UPDATE COM FILTRO (por ID)
    public boolean atualizarNomePorId(int idPerfil, String novoNome) {
        connectToDb();
        String sql = "UPDATE Perfil SET nome_perfil = ? WHERE id_perfil = ?";
        try {
            pst = connection.prepareStatement(sql);
            pst.setString(1, novoNome);
            pst.setInt(2, idPerfil);
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erro ao atualizar perfil: " + e.getMessage());
            return false;
        } finally {
            fecharRecursos();
        }
    }

    // UPDATE SEM FILTRO (todos os registros)
    public boolean atualizarClassificacaoTodos(String novaClassificacao) {
        connectToDb();
        String sql = "UPDATE Perfil SET classificacao_idade = ?";
        try {
            pst = connection.prepareStatement(sql);
            pst.setString(1, novaClassificacao);
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erro ao atualizar classificação de todos os perfis: " + e.getMessage());
            return false;
        } finally {
            fecharRecursos();
        }
    }

    // DELETE COM FILTRO OBRIGATÓRIO (por ID)
    public boolean removerPerfil(int idPerfil) {
        connectToDb();
        String sql = "DELETE FROM Perfil WHERE id_perfil = ?";
        try {
            pst = connection.prepareStatement(sql);
            pst.setInt(1, idPerfil);
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erro ao remover perfil: " + e.getMessage());
            return false;
        } finally {
            fecharRecursos();
        }
    }
}
