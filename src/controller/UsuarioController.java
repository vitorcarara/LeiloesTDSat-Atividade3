package controller;

import dao.UsuarioDAO;
import model.Usuario;

public class UsuarioController {
    public boolean cadastrarUsuario(String nome, String email, String senha) {
        Usuario usuario = new Usuario(nome, email, senha);
        UsuarioDAO dao = new UsuarioDAO();
        return dao.salvar(usuario);
    }
}