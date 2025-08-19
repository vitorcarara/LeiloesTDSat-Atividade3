package view;

import controller.UsuarioController;
import javax.swing.*;
import java.awt.event.*;

public class UsuarioView extends JFrame {

    private JTextField campoNome;
    private JTextField campoEmail;
    private JPasswordField campoSenha;
    private JButton botaoCadastrar;

    public UsuarioView() {
        setTitle("Cadastro de Usuário");
        setSize(300, 250);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        JLabel labelNome = new JLabel("Nome:");
        labelNome.setBounds(20, 20, 80, 25);
        add(labelNome);

        campoNome = new JTextField();
        campoNome.setBounds(100, 20, 160, 25);
        add(campoNome);

        JLabel labelEmail = new JLabel("Email:");
        labelEmail.setBounds(20, 60, 80, 25);
        add(labelEmail);

        campoEmail = new JTextField();
        campoEmail.setBounds(100, 60, 160, 25);
        add(campoEmail);

        JLabel labelSenha = new JLabel("Senha:");
        labelSenha.setBounds(20, 100, 80, 25);
        add(labelSenha);

        campoSenha = new JPasswordField();
        campoSenha.setBounds(100, 100, 160, 25);
        add(campoSenha);

        botaoCadastrar = new JButton("Cadastrar");
        botaoCadastrar.setBounds(80, 150, 120, 30);
        add(botaoCadastrar);

        botaoCadastrar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String nome = campoNome.getText();
                String email = campoEmail.getText();
                String senha = new String(campoSenha.getPassword());

                UsuarioController controller = new UsuarioController();
                controller.cadastrarUsuario(nome, email, senha);

                JOptionPane.showMessageDialog(null, "Usuário cadastrado com sucesso!");
                campoNome.setText("");
                campoEmail.setText("");
                campoSenha.setText("");
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new UsuarioView();
    }
}