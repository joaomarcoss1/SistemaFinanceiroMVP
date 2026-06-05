package br.uema.sistemafinanceiro.controller;

import br.uema.sistemafinanceiro.app.App;
import br.uema.sistemafinanceiro.dao.UsuarioDAO;
import br.uema.sistemafinanceiro.model.Usuario;
import br.uema.sistemafinanceiro.util.AlertUtil;
import br.uema.sistemafinanceiro.util.ValidationUtil;
import br.uema.sistemafinanceiro.view.LoginView;

import java.util.Optional;

public class LoginController {
    private final App app;
    private final UsuarioDAO usuarioDAO = new UsuarioDAO();
    private final LoginView view;

    public LoginController(App app) {
        this.app = app;
        this.view = new LoginView();
        this.view.setOnLogin(this::login);
    }

    public LoginView getView() {
        return view;
    }

    private void login() {
        String usuario = view.getUsuario();
        String senha = view.getSenha();

        if (ValidationUtil.isBlank(usuario) || ValidationUtil.isBlank(senha)) {
            view.showInlineError("Informe usuario e senha para continuar.");
            return;
        }

        Optional<Usuario> autenticado = usuarioDAO.autenticar(usuario, senha);
        if (autenticado.isPresent()) {
            view.clearInlineError();
            app.showMainLayout(autenticado.get());
        } else {
            view.showInlineError("Usuario ou senha incorretos. Tente admin / 123456.");
            AlertUtil.warning("Acesso nao autorizado", "Nao foi possivel entrar com os dados informados.");
        }
    }
}
