package view;

import controller.UsuarioController;
import javax.swing.*;

public class TelaCadastroUsuario extends JFrame {
    private JTextField campoNome;
    private JTextField campoEmail;
    private JTextField campoSenha;
    private JButton botaoSalvar;

    public TelaCadastroUsuario() {
        setTitle("Cadastro de Usuário");
        setSize(350, 250);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel labelNome = new JLabel("Nome:");
        labelNome.setBounds(20, 20, 80, 25);
        add(labelNome);

        campoNome = new JTextField();
        campoNome.setBounds(100, 20, 200, 25);
        add(campoNome);

        JLabel labelEmail = new JLabel("Email:");
        labelEmail.setBounds(20, 60, 80, 25);
        add(labelEmail);

        campoEmail = new JTextField();
        campoEmail.setBounds(100, 60, 200, 25);
        add(campoEmail);

        JLabel labelSenha = new JLabel("Senha:");
        labelSenha.setBounds(20, 100, 80, 25);
        add(labelSenha);

        campoSenha = new JTextField();
        campoSenha.setBounds(100, 100, 200, 25);
        add(campoSenha);

        botaoSalvar = new JButton("Salvar");
        botaoSalvar.setBounds(100, 150, 100, 30);
        add(botaoSalvar);

        botaoSalvar.addActionListener(e -> salvarUsuario());

        setVisible(true);
    }

    private void salvarUsuario() {
        String nome = campoNome.getText();
        String email = campoEmail.getText();
        String senha = campoSenha.getText();

        if (nome.isEmpty() || email.isEmpty() || senha.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preencha todos os campos.");
            return;
        }

        UsuarioController controller = new UsuarioController();
        boolean sucesso = controller.cadastrarUsuario(nome, email, senha);

        if (sucesso) {
            JOptionPane.showMessageDialog(this, "Usuário cadastrado com sucesso!");
            campoNome.setText("");
            campoEmail.setText("");
            campoSenha.setText("");
        } else {
            JOptionPane.showMessageDialog(this, "Erro ao cadastrar usuário.");
        }
    }
}