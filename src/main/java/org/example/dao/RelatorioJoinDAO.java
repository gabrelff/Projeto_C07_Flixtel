package org.example.dao;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class RelatorioJoinDAO extends ConnectionDAO {

    // JOIN 1:1 (Usuario + Assinaturas)
    public List<String> consultarJoin1Para1() {
        List<String> resultados = new ArrayList<>();
        connectToDb();
        String sql = "SELECT u.nome_completo, u.email, a.tipo_plano, a.valor_mensalidade " +
                     "FROM Usuario u " +
                     "INNER JOIN Assinaturas a ON u.id_usuario = a.id_usuario_assinatura";
        try {
            st = connection.createStatement();
            rs = st.executeQuery(sql);
            while (rs.next()) {
                String linha = "Usuário: " + rs.getString("nome_completo") +
                        " (" + rs.getString("email") + ") | Plano: " +
                        rs.getString("tipo_plano") + " - R$ " +
                        rs.getDouble("valor_mensalidade");
                resultados.add(linha);
            }
        } catch (SQLException e) {
            System.out.println("Erro no JOIN 1:1: " + e.getMessage());
        } finally {
            fecharRecursos();
        }
        return resultados;
    }

    // JOIN 1:N (Usuario + Perfil)
    public List<String> consultarJoin1ParaN() {
        List<String> resultados = new ArrayList<>();
        connectToDb();
        String sql = "SELECT u.nome_completo AS dono_da_conta, p.nome_perfil, p.classificacao_idade " +
                     "FROM Usuario u " +
                     "INNER JOIN Perfil p ON u.id_usuario = p.id_usuario " +
                     "ORDER BY u.nome_completo";
        try {
            st = connection.createStatement();
            rs = st.executeQuery(sql);
            while (rs.next()) {
                String linha = "Dono da Conta: " + rs.getString("dono_da_conta") +
                        " | Perfil: " + rs.getString("nome_perfil") +
                        " (Classificação: " + rs.getString("classificacao_idade") + ")";
                resultados.add(linha);
            }
        } catch (SQLException e) {
            System.out.println("Erro no JOIN 1:N: " + e.getMessage());
        } finally {
            fecharRecursos();
        }
        return resultados;
    }

    // JOIN N:M (Perfil + Historico_Assistido + Filme)
    public List<String> consultarJoinNParaMHistorico() {
        List<String> resultados = new ArrayList<>();
        connectToDb();
        String sql = "SELECT p.nome_perfil, f.titulo AS filme_assistido, h.data_visualizacao " +
                     "FROM Perfil p " +
                     "INNER JOIN Historico_Assistido h ON p.id_perfil = h.ha_id_perfil " +
                     "INNER JOIN Filme f ON h.ha_id_filme = f.id_filme " +
                     "ORDER BY h.data_visualizacao DESC";
        try {
            st = connection.createStatement();
            rs = st.executeQuery(sql);
            while (rs.next()) {
                String linha = "Perfil: " + rs.getString("nome_perfil") +
                        " | Assistiu: " + rs.getString("filme_assistido") +
                        " | Data: " + rs.getString("data_visualizacao");
                resultados.add(linha);
            }
        } catch (SQLException e) {
            System.out.println("Erro no JOIN N:M (Histórico): " + e.getMessage());
        } finally {
            fecharRecursos();
        }
        return resultados;
    }

    // JOIN N:M Extra (Filme + Elenco + Ator)
    public List<String> consultarJoinNParaMElenco() {
        List<String> resultados = new ArrayList<>();
        connectToDb();
        String sql = "SELECT f.titulo AS nome_filme, a.nome_artistico AS ator, e.nome_personagem AS personagem " +
                     "FROM Filme f " +
                     "INNER JOIN Elenco e ON f.id_filme = e.elenco_id_filme " +
                     "INNER JOIN Ator a ON e.elenco_id_ator = a.id_ator";
        try {
            st = connection.createStatement();
            rs = st.executeQuery(sql);
            while (rs.next()) {
                String linha = "Filme: " + rs.getString("nome_filme") +
                        " | Ator: " + rs.getString("ator") +
                        " | Personagem: " + rs.getString("personagem");
                resultados.add(linha);
            }
        } catch (SQLException e) {
            System.out.println("Erro no JOIN N:M (Elenco): " + e.getMessage());
        } finally {
            fecharRecursos();
        }
        return resultados;
    }
}
