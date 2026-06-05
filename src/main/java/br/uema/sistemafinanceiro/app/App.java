package br.uema.sistemafinanceiro.app;

import br.uema.sistemafinanceiro.controller.LoginController;
import br.uema.sistemafinanceiro.database.DatabaseManager;
import br.uema.sistemafinanceiro.model.Usuario;
import br.uema.sistemafinanceiro.view.MainLayout;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {
    private Stage primaryStage;

    @Override
    public void start(Stage stage) {
        this.primaryStage = stage;
        DatabaseManager.initializeDatabase();

        primaryStage.setTitle("Sistema Financeiro MVP");
        primaryStage.setMinWidth(1100);
        primaryStage.setMinHeight(720);
        showLogin();
        primaryStage.show();
    }

    public void showLogin() {
        LoginController controller = new LoginController(this);
        Scene scene = new Scene(controller.getView().getRoot(), 1100, 720);
        applyStyles(scene);
        primaryStage.setScene(scene);
        primaryStage.centerOnScreen();
    }

    public void showMainLayout(Usuario usuario) {
        MainLayout layout = new MainLayout(this, usuario);
        Scene scene = new Scene(layout.getRoot(), 1180, 760);
        applyStyles(scene);
        primaryStage.setScene(scene);
        primaryStage.centerOnScreen();
    }

    private void applyStyles(Scene scene) {
        String css = getClass().getResource("/styles/app.css").toExternalForm();
        scene.getStylesheets().add(css);
    }
}
