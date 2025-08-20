package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import leiloestdsat.item.Produto;
import dao.Conexao;

public class ProdutosDAO {

    public void venderProduto(int idProduto) {
        String sql = "UPDATE produtos SET status = 'Vendido' WHERE id = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idProduto);
            stmt.executeUpdate();
            System.out.println("Produto vendido com sucesso!");

        } catch (SQLException e) {
            System.out.println("Erro ao vender produto: " + e.getMessage());
        }
    }

    public List<Produto> listarProdutosVendidos() {
        List<Produto> vendidos = new ArrayList<>();
        String sql = "SELECT * FROM produtos WHERE status = 'Vendido'";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Produto p = new Produto();
                p.setId(rs.getInt("id"));
                p.setNome(rs.getString("nome"));
                p.setPreco(rs.getDouble("preco"));
                p.setStatus(rs.getString("status"));
                vendidos.add(p);
            }

        } catch (SQLException e) {
            System.out.println("Erro ao listar produtos vendidos: " + e.getMessage());
        }

        return vendidos;
    }

    public List<Produto> listarProdutosDisponiveis() {
        List<Produto> disponiveis = new ArrayList<>();
        String sql = "SELECT * FROM produtos WHERE status != 'Vendido'";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Produto p = new Produto();
                p.setId(rs.getInt("id"));
                p.setNome(rs.getString("nome"));
                p.setPreco(rs.getDouble("preco"));
                p.setStatus(rs.getString("status"));
                disponiveis.add(p);
            }

        } catch (SQLException e) {
            System.out.println("Erro ao listar produtos disponíveis: " + e.getMessage());
        }

        return disponiveis;
    }
}