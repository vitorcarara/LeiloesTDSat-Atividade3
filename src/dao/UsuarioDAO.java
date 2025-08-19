package dao;

import model.Usuario;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class UsuarioDAO {
    public boolean salvar(Usuario usuario) {
        Connection conn = Conexao.conectar();
        if (conn == null) {
            System.out.println("Conexão falhou.");
            return false;
        }

        String sql = "INSERT INTO usuarios (nome, email, senha) VALUES (?, ?, ?)";
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, usuario.getNome());
            stmt.setString(2, usuario.getEmail());
            stmt.setString(3, usuario.getSenha());
            stmt.executeUpdate();
            return true;
        } catch (Exception e) {
            System.out.println("Erro ao salvar: " + e.getMessage());
            return false;
        }
    }
}