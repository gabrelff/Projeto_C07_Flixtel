package org.example.dao;

import org.example.model.Ator;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AtorDAO extends ConnectionDAO {

    // INSERT
    public boolean inserirAtor(Ator ator) {
        connectToDb();
        String sql = "INSERT INTO Ator (nome_artistico, nacionalidade, data_nascimento) VALUES (?, ?, ?)";
        try {
            pst = connection.prepareStatement(sql);
            pst.setString(1, ator.getNomeArtistico());
            pst.setString(2, ator.getNacionalidade());
            pst.setString(3, ator.getDataNascimento());
            pst.execute();
            return true;
        } catch (SQLException e) {
            System.out.println("Erro ao inserir ator: " + e.getMessage());
            return false;
        } finally {
            fecharRecursos();
        }
    }

    // SELECT GERAL
    public List<Ator> listarAtores() {
        List<Ator> atores = new ArrayList<>();
        connectToDb();
        String sql = "SELECT * FROM Ator ORDER BY id_ator";
        try {
            st = connection.createStatement();
            rs = st.executeQuery(sql);
            while (rs.next()) {
                atores.add(new Ator(
                        rs.getInt("id_ator"),
                        rs.getString("nome_artistico"),
                        rs.getString("nacionalidade"),
                        rs.getString("data_nascimento")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar atores: " + e.getMessage());
        } finally {
            fecharRecursos();
        }
        return atores;
    }

    // SELECT COM FILTRO (por nacionalidade)
    public List<Ator> buscarPorNacionalidade(String nacionalidade) {
        List<Ator> atores = new ArrayList<>();
        connectToDb();
        String sql = "SELECT * FROM Ator WHERE nacionalidade LIKE ?";
        try {
            pst = connection.prepareStatement(sql);
            pst.setString(1, "%" + nacionalidade + "%");
            rs = pst.executeQuery();
            while (rs.next()) {
                atores.add(new Ator(
                        rs.getInt("id_ator"),
                        rs.getString("nome_artistico"),
                        rs.getString("nacionalidade"),
                        rs.getString("data_nascimento")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Erro ao buscar atores por nacionalidade: " + e.getMessage());
        } finally {
            fecharRecursos();
        }
        return atores;
    }

    // UPDATE COM FILTRO (por ID)
    public boolean atualizarNomePorId(int idAtor, String novoNome) {
        connectToDb();
        String sql = "UPDATE Ator SET nome_artistico = ? WHERE id_ator = ?";
        try {
            pst = connection.prepareStatement(sql);
            pst.setString(1, novoNome);
            pst.setInt(2, idAtor);
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erro ao atualizar ator: " + e.getMessage());
            return false;
        } finally {
            fecharRecursos();
        }
    }

    // UPDATE SEM FILTRO (todos os registros)
    public boolean atualizarNacionalidadeTodos(String novaNacionalidade) {
        connectToDb();
        String sql = "UPDATE Ator SET nacionalidade = ?";
        try {
            pst = connection.prepareStatement(sql);
            pst.setString(1, novaNacionalidade);
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erro ao atualizar nacionalidade de todos os atores: " + e.getMessage());
            return false;
        } finally {
            fecharRecursos();
        }
    }

    // DELETE COM FILTRO OBRIGATÓRIO (por ID)
    public boolean removerAtor(int idAtor) {
        connectToDb();
        String sql = "DELETE FROM Ator WHERE id_ator = ?";
        try {
            pst = connection.prepareStatement(sql);
            pst.setInt(1, idAtor);
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erro ao remover ator: " + e.getMessage());
            return false;
        } finally {
            fecharRecursos();
        }
    }
}
