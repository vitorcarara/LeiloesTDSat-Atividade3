package view;

import leiloestdsat.item.Produto;
import dao.ProdutosDAO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;
import java.util.List;

public class TelaListagemProduto extends JFrame {

    private JTable tabelaProdutos;
    private JButton botaoVender;
    private DefaultTableModel modelo;

    public TelaListagemProduto() {
        setTitle("Produtos Disponíveis");
        setSize(500, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        modelo = new DefaultTableModel();
        modelo.addColumn("ID");
        modelo.addColumn("Nome");
        modelo.addColumn("Preço");
        modelo.addColumn("Status");

        tabelaProdutos = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabelaProdutos);
        scroll.setBounds(20, 20, 440, 200);
        add(scroll);

        botaoVender = new JButton("Vender");
        botaoVender.setBounds(180, 250, 120, 30);
        add(botaoVender);

        botaoVender.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int linhaSelecionada = tabelaProdutos.getSelectedRow();
                if (linhaSelecionada != -1) {
                    int idProduto = (int) modelo.getValueAt(linhaSelecionada, 0);
                    ProdutosDAO dao = new ProdutosDAO();
                    dao.venderProduto(idProduto);
                    JOptionPane.showMessageDialog(null, "Produto vendido com sucesso!");
                    carregarProdutos();
                } else {
                    JOptionPane.showMessageDialog(null, "Selecione um produto para vender.");
                }
            }
        });

        carregarProdutos();
        setVisible(true);
    }

    private void carregarProdutos() {
        modelo.setRowCount(0);
        ProdutosDAO dao = new ProdutosDAO();
        List<Produto> lista = dao.listarProdutosDisponiveis();
        for (Produto p : lista) {
            modelo.addRow(new Object[]{p.getId(), p.getNome(), p.getPreco(), p.getStatus()});
        }
    }

    public static void main(String[] args) {
        new TelaListagemProduto();
    }
}