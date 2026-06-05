package br.uema.sistemafinanceiro.view;

import br.uema.sistemafinanceiro.app.App;
import br.uema.sistemafinanceiro.controller.ContaController;
import br.uema.sistemafinanceiro.controller.DashboardController;
import br.uema.sistemafinanceiro.controller.FuncionarioController;
import br.uema.sistemafinanceiro.model.Usuario;
import javafx.animation.FadeTransition;
import javafx.animation.TranslateTransition;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.util.Duration;

public class MainLayout {
    private final App app;
    private final Usuario usuario;
    private final BorderPane root = new BorderPane();
    private final StackPane content = new StackPane();
    private Button activeButton;

    public MainLayout(App app, Usuario usuario) {
        this.app = app;
        this.usuario = usuario;
        build();
        showDashboard();
    }

    public Parent getRoot() {
        return root;
    }

    private void build() {
        root.getStyleClass().add("app-root");
        root.setLeft(buildSidebar());
        root.setCenter(content);
    }

    private VBox buildSidebar() {
        VBox sidebar = new VBox(14);
        sidebar.setPadding(new Insets(26, 18, 20, 18));
        sidebar.setPrefWidth(260);
        sidebar.getStyleClass().add("sidebar");

        Label logo = new Label("SF");
        logo.getStyleClass().add("logo-mark");
        Label title = new Label("Sistema Financeiro");
        title.getStyleClass().add("sidebar-title");
        Label user = new Label(usuario.getNome() + " - " + usuario.getPerfil());
        user.getStyleClass().add("sidebar-user");

        Button dashboard = navButton("Dashboard", this::showDashboard);
        Button funcionarios = navButton("Funcionarios", this::showFuncionarios);
        Button contas = navButton("Contas", this::showContas);
        Button sobre = navButton("Sobre o MVP", this::showSobre);
        Button sair = navButton("Sair", app::showLogin);
        sair.getStyleClass().add("danger-nav");

        VBox spacer = new VBox();
        VBox.setVgrow(spacer, Priority.ALWAYS);

        sidebar.getChildren().addAll(logo, title, user, dashboard, funcionarios, contas, sobre, spacer, sair);
        activeButton = dashboard;
        dashboard.getStyleClass().add("nav-active");
        return sidebar;
    }

    private Button navButton(String text, Runnable action) {
        Button button = new Button(text);
        button.getStyleClass().add("nav-button");
        button.setMaxWidth(Double.MAX_VALUE);
        button.setOnAction(event -> {
            if (activeButton != null) {
                activeButton.getStyleClass().remove("nav-active");
            }
            activeButton = button;
            button.getStyleClass().add("nav-active");
            action.run();
        });
        return button;
    }

    private void setContent(Node node) {
        content.getChildren().setAll(node);
        FadeTransition fade = new FadeTransition(Duration.millis(260), node);
        fade.setFromValue(0.2);
        fade.setToValue(1);
        TranslateTransition translate = new TranslateTransition(Duration.millis(260), node);
        translate.setFromY(10);
        translate.setToY(0);
        fade.play();
        translate.play();
    }

    private void showDashboard() {
        setContent(new DashboardController().getView().getRoot());
    }

    private void showFuncionarios() {
        setContent(new FuncionarioController().getView().getRoot());
    }

    private void showContas() {
        setContent(new ContaController().getView().getRoot());
    }

    private void showSobre() {
        VBox page = new VBox(18);
        page.setPadding(new Insets(30));
        page.getStyleClass().add("page");

        Label title = new Label("Sobre o MVP");
        title.getStyleClass().add("page-title");
        Label subtitle = new Label("Protótipo desktop para demonstrar a solução tecnológica proposta na disciplina.");
        subtitle.getStyleClass().add("page-subtitle");

        VBox grid = new VBox(14,
                topic("Problema identificado", "Pequenas organizações muitas vezes controlam funcionários, contas e vencimentos em planilhas ou anotações dispersas, aumentando risco de atraso e perda de previsibilidade."),
                topic("Solução proposta", "Um sistema desktop local com autenticação, cadastro de funcionários, controle de contas a pagar, painel financeiro e alertas de vencimentos próximos."),
                topic("Funcionalidade principal", "Centralizar informações financeiras básicas e destacar contas pendentes e vencimentos dos próximos 7 dias."),
                topic("Tecnologias utilizadas", "Java 17, JavaFX, SQLite, JDBC, Maven, CSS e arquitetura MVC."),
                topic("O que já funciona", "Login, criação automática do banco, usuário padrão, CRUD de funcionários, CRUD de contas, dashboard e consultas persistidas em SQLite."),
                topic("Melhorias futuras", "Criptografia de senha, perfis com permissões, relatórios em PDF, filtros avançados, backups e gráficos financeiros.")
        );

        page.getChildren().addAll(title, subtitle, grid);
        ScrollPane scroll = new ScrollPane(page);
        scroll.setFitToWidth(true);
        scroll.getStyleClass().add("page-scroll");
        setContent(scroll);
    }

    private VBox topic(String heading, String body) {
        Label h = new Label(heading);
        h.getStyleClass().add("topic-title");
        Label b = new Label(body);
        b.setWrapText(true);
        b.getStyleClass().add("topic-body");
        VBox box = new VBox(8, h, b);
        box.setAlignment(Pos.TOP_LEFT);
        box.getStyleClass().add("topic-card");
        return box;
    }
}
