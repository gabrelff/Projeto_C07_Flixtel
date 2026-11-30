package org.example.dao;

import org.example.model.Elenco;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ElencoDAO extends ConnectionDAO {

    // INSERT
    public boolean inserirElenco(Elenco elenco) {
        connectToDb();
        String sql = "INSERT INTO Elenco (elenco_id_ator, elenco_id_filme, nome_personagem) VALUES (?, ?, ?)";
        try {
            pst = connection.prepareStatement(sql);
            pst.setInt(1, elenco.getElencoIdAtor());
            pst.setInt(2, elenco.getElencoIdFilme());
            pst.setString(3, elenco.getNomePersonagem());
            pst.execute();
            return true;
        } catch (SQLException e) {
            System.out.println("Erro ao inserir no elenco: " + e.getMessage());
            return false;
        } finally {
            fecharRecursos();
        }
    }

    // SELECT GERAL
    public List<Elenco> listarElenco() {
        List<Elenco> lista = new ArrayList<>();
        connectToDb();
        String sql = "SELECT * FROM Elenco ORDER BY elenco_id_filme, elenco_id_ator";
        try {
            st = connection.createStatement();
            rs = st.executeQuery(sql);
            while (rs.next()) {
                lista.add(new Elenco(
                        rs.getInt("elenco_id_ator"),
                        rs.getInt("elenco_id_filme"),
                        rs.getString("nome_personagem")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar elenco: " + e.getMessage());
        } finally {
            fecharRecursos();
        }
        return lista;
    }

    // SELECT COM FILTRO (por ID do filme)
    public List<Elenco> buscarPorFilme(int idFilme) {
        List<Elenco> lista = new ArrayList<>();
        connectToDb();
        String sql = "SELECT * FROM Elenco WHERE elenco_id_filme = ?";
        try {
            pst = connection.prepareStatement(sql);
            pst.setInt(1, idFilme);
            rs = pst.executeQuery();
            while (rs.next()) {
                lista.add(new Elenco(
                        rs.getInt("elenco_id_ator"),
                        rs.getInt("elenco_id_filme"),
                        rs.getString("nome_personagem")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Erro ao buscar elenco por filme: " + e.getMessage());
        } finally {
            fecharRecursos();
        }
        return lista;
    }

    // UPDATE COM FILTRO (por ID do ator e ID do filme)
    public boolean atualizarPersonagemPorIds(int idAtor, int idFilme, String novoPersonagem) {
        connectToDb();
        String sql = "UPDATE Elenco SET nome_personagem = ? WHERE elenco_id_ator = ? AND elenco_id_filme = ?";
        try {
            pst = connection.prepareStatement(sql);
            pst.setString(1, novoPersonagem);
            pst.setInt(2, idAtor);
            pst.setInt(3, idFilme);
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erro ao atualizar personagem: " + e.getMessage());
            return false;
        } finally {
            fecharRecursos();
        }
    }

    // UPDATE SEM FILTRO (todos os registros)
    public boolean atualizarPersonagemTodos(String novoPersonagem) {
        connectToDb();
        String sql = "UPDATE Elenco SET nome_personagem = ?";
        try {
            pst = connection.prepareStatement(sql);
            pst.setString(1, novoPersonagem);
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erro ao atualizar todos os personagens: " + e.getMessage());
            return false;
        } finally {
            fecharRecursos();
        }
    }

    // DELETE COM FILTRO OBRIGATÓRIO (por ID do ator e ID do filme)
    public boolean removerElenco(int idAtor, int idFilme) {
        connectToDb();
        String sql = "DELETE FROM Elenco WHERE elenco_id_ator = ? AND elenco_id_filme = ?";
        try {
            pst = connection.prepareStatement(sql);
            pst.setInt(1, idAtor);
            pst.setInt(2, idFilme);
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erro ao remover do elenco: " + e.getMessage());
            return false;
        } finally {
            fecharRecursos();
        }
    }
}
