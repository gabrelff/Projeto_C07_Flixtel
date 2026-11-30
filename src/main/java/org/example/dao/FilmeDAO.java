package org.example.dao;

import org.example.model.Filme;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class FilmeDAO extends ConnectionDAO {

    // INSERT
    public boolean inserirFilme(Filme filme) {
        connectToDb();
        String sql = "INSERT INTO Filme (titulo, duracao_minutos, ano_lancamento, sinopse, classificacao_idade) VALUES (?, ?, ?, ?, ?)";
        try {
            pst = connection.prepareStatement(sql);
            pst.setString(1, filme.getTitulo());
            pst.setInt(2, filme.getDuracaoMinutos());
            pst.setInt(3, filme.getAnoLancamento());
            pst.setString(4, filme.getSinopse());
            pst.setString(5, filme.getClassificacaoIdade());
            pst.execute();
            return true;
        } catch (SQLException e) {
            System.out.println("Erro ao inserir filme: " + e.getMessage());
            return false;
        } finally {
            fecharRecursos();
        }
    }

    // SELECT GERAL
    public List<Filme> listarFilmes() {
        List<Filme> filmes = new ArrayList<>();
        connectToDb();
        String sql = "SELECT * FROM Filme ORDER BY id_filme";
        try {
            st = connection.createStatement();
            rs = st.executeQuery(sql);
            while (rs.next()) {
                filmes.add(new Filme(
                        rs.getInt("id_filme"),
                        rs.getString("titulo"),
                        rs.getInt("duracao_minutos"),
                        rs.getInt("ano_lancamento"),
                        rs.getString("sinopse"),
                        rs.getString("classificacao_idade")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar filmes: " + e.getMessage());
        } finally {
            fecharRecursos();
        }
        return filmes;
    }

    // SELECT COM FILTRO (por classificação de idade)
    public List<Filme> buscarPorClassificacao(String classificacao) {
        List<Filme> filmes = new ArrayList<>();
        connectToDb();
        String sql = "SELECT * FROM Filme WHERE classificacao_idade = ?";
        try {
            pst = connection.prepareStatement(sql);
            pst.setString(1, classificacao);
            rs = pst.executeQuery();
            while (rs.next()) {
                filmes.add(new Filme(
                        rs.getInt("id_filme"),
                        rs.getString("titulo"),
                        rs.getInt("duracao_minutos"),
                        rs.getInt("ano_lancamento"),
                        rs.getString("sinopse"),
                        rs.getString("classificacao_idade")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Erro ao buscar filmes por classificação: " + e.getMessage());
        } finally {
            fecharRecursos();
        }
        return filmes;
    }

    // UPDATE COM FILTRO (por ID)
    public boolean atualizarDuracaoPorId(int idFilme, int novaDuracao) {
        connectToDb();
        String sql = "UPDATE Filme SET duracao_minutos = ? WHERE id_filme = ?";
        try {
            pst = connection.prepareStatement(sql);
            pst.setInt(1, novaDuracao);
            pst.setInt(2, idFilme);
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erro ao atualizar filme: " + e.getMessage());
            return false;
        } finally {
            fecharRecursos();
        }
    }

    // UPDATE SEM FILTRO (todos os registros)
    public boolean atualizarClassificacaoTodos(String novaClassificacao) {
        connectToDb();
        String sql = "UPDATE Filme SET classificacao_idade = ?";
        try {
            pst = connection.prepareStatement(sql);
            pst.setString(1, novaClassificacao);
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erro ao atualizar classificação de todos os filmes: " + e.getMessage());
            return false;
        } finally {
            fecharRecursos();
        }
    }

    // DELETE COM FILTRO OBRIGATÓRIO (por ID)
    public boolean removerFilme(int idFilme) {
        connectToDb();
        String sql = "DELETE FROM Filme WHERE id_filme = ?";
        try {
            pst = connection.prepareStatement(sql);
            pst.setInt(1, idFilme);
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erro ao remover filme: " + e.getMessage());
            return false;
        } finally {
            fecharRecursos();
        }
    }
}
