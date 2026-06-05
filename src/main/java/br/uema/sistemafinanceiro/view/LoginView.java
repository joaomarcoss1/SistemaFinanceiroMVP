package br.uema.sistemafinanceiro.view;

import javafx.animation.FadeTransition;
import javafx.animation.TranslateTransition;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.util.Duration;

public class LoginView {
    private final StackPane root = new StackPane();
    private final TextField usuarioField = new TextField();
    private final PasswordField senhaField = new PasswordField();
    private final Label errorLabel = new Label();
    private Runnable onLogin;

    public LoginView() {
        build();
    }

    public Parent getRoot() {
        return root;
    }

    public String getUsuario() {
        return usuarioField.getText().trim();
    }

    public String getSenha() {
        return senhaField.getText();
    }

    public void setOnLogin(Runnable onLogin) {
        this.onLogin = onLogin;
    }

    public void showInlineError(String message) {
        errorLabel.setText(message);
        errorLabel.setVisible(true);
    }

    public void clearInlineError() {
        errorLabel.setVisible(false);
        errorLabel.setText("");
    }

    private void build() {
        root.getStyleClass().add("login-background");

        VBox hero = new VBox(12);
        hero.setAlignment(Pos.CENTER_LEFT);
        hero.setPadding(new Insets(52));
        hero.getStyleClass().add("login-hero");

        Label badge = new Label("MVP academico");
        badge.getStyleClass().add("badge");
        Label title = new Label("Sistema Financeiro MVP");
        title.getStyleClass().add("login-title");
        Label description = new Label("Controle local de funcionarios, contas a pagar, vencimentos e previsoes basicas para pequenas organizacoes.");
        description.getStyleClass().add("login-description");
        description.setWrapText(true);
        hero.getChildren().addAll(badge, title, description);

        VBox form = new VBox(14);
        form.setAlignment(Pos.CENTER_LEFT);
        form.setMaxWidth(380);
        form.getStyleClass().add("login-card");

        Label formTitle = new Label("Entrar no sistema");
        formTitle.getStyleClass().add("section-title");
        Label formSub = new Label("Use o usuario padrao para demonstracao.");
        formSub.getStyleClass().add("muted-label");

        usuarioField.setPromptText("Usuario");
        senhaField.setPromptText("Senha");
        usuarioField.getStyleClass().add("input");
        senhaField.getStyleClass().add("input");

        Button entrar = new Button("Entrar");
        entrar.getStyleClass().addAll("primary-button", "full-button");
        entrar.setDefaultButton(true);
        entrar.setOnAction(event -> {
            if (onLogin != null) {
                onLogin.run();
            }
        });

        errorLabel.getStyleClass().add("error-label");
        errorLabel.setVisible(false);

        Label hint = new Label("Usuario: admin  |  Senha: 123456");
        hint.getStyleClass().add("hint-label");

        form.getChildren().addAll(formTitle, formSub, usuarioField, senhaField, errorLabel, entrar, hint);

        HBox content = new HBox(44, hero, form);
        content.setAlignment(Pos.CENTER);
        content.setPadding(new Insets(32));
        root.getChildren().add(content);

        FadeTransition fade = new FadeTransition(Duration.millis(650), content);
        fade.setFromValue(0);
        fade.setToValue(1);
        TranslateTransition slide = new TranslateTransition(Duration.millis(650), form);
        slide.setFromY(28);
        slide.setToY(0);
        fade.play();
        slide.play();
    }
}
