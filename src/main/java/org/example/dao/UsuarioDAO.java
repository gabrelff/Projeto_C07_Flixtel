package org.example.dao;

import org.example.model.Usuario;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO extends ConnectionDAO {

    // INSERT
    public boolean inserirUsuario(Usuario usuario) {
        connectToDb();
        String sql = "INSERT INTO Usuario (nome_completo, email, senha, data_cadastro) VALUES (?, ?, ?, ?)";
        try {
            pst = connection.prepareStatement(sql);
            pst.setString(1, usuario.getNomeCompleto());
            pst.setString(2, usuario.getEmail());
            pst.setString(3, usuario.getSenha());
            pst.setString(4, usuario.getDataCadastro());
            pst.execute();
            return true;
        } catch (SQLException e) {
            System.out.println("Erro ao inserir usuário: " + e.getMessage());
            return false;
        } finally {
            fecharRecursos();
        }
    }

    // SELECT GERAL (exibir todos os registros)
    public List<Usuario> listarUsuarios() {
        List<Usuario> usuarios = new ArrayList<>();
        connectToDb();
        String sql = "SELECT * FROM Usuario ORDER BY id_usuario";
        try {
            st = connection.createStatement();
            rs = st.executeQuery(sql);
            while (rs.next()) {
                usuarios.add(new Usuario(
                        rs.getInt("id_usuario"),
                        rs.getString("nome_completo"),
                        rs.getString("email"),
                        rs.getString("senha"),
                        rs.getString("data_cadastro")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar usuários: " + e.getMessage());
        } finally {
            fecharRecursos();
        }
        return usuarios;
    }

    // SELECT COM FILTRO (pesquisar por nome)
    public List<Usuario> buscarPorNome(String nome) {
        List<Usuario> usuarios = new ArrayList<>();
        connectToDb();
        String sql = "SELECT * FROM Usuario WHERE nome_completo LIKE ?";
        try {
            pst = connection.prepareStatement(sql);
            pst.setString(1, "%" + nome + "%");
            rs = pst.executeQuery();
            while (rs.next()) {
                usuarios.add(new Usuario(
                        rs.getInt("id_usuario"),
                        rs.getString("nome_completo"),
                        rs.getString("email"),
                        rs.getString("senha"),
                        rs.getString("data_cadastro")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Erro ao buscar usuário: " + e.getMessage());
        } finally {
            fecharRecursos();
        }
        return usuarios;
    }

    // UPDATE COM FILTRO (por ID)
    public boolean atualizarEmailPorId(int idUsuario, String novoEmail) {
        connectToDb();
        String sql = "UPDATE Usuario SET email = ? WHERE id_usuario = ?";
        try {
            pst = connection.prepareStatement(sql);
            pst.setString(1, novoEmail);
            pst.setInt(2, idUsuario);
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erro ao atualizar usuário: " + e.getMessage());
            return false;
        } finally {
            fecharRecursos();
        }
    }

    // UPDATE SEM FILTRO (todos os registros)
    public boolean atualizarSenhaTodos(String novaSenha) {
        connectToDb();
        String sql = "UPDATE Usuario SET senha = ?";
        try {
            pst = connection.prepareStatement(sql);
            pst.setString(1, novaSenha);
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erro ao atualizar todos os usuários: " + e.getMessage());
            return false;
        } finally {
            fecharRecursos();
        }
    }

    // DELETE COM FILTRO OBRIGATÓRIO (por ID)
    public boolean removerUsuario(int idUsuario) {
        connectToDb();
        String sql = "DELETE FROM Usuario WHERE id_usuario = ?";
        try {
            pst = connection.prepareStatement(sql);
            pst.setInt(1, idUsuario);
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erro ao remover usuário: " + e.getMessage());
            return false;
        } finally {
            fecharRecursos();
        }
    }
}
