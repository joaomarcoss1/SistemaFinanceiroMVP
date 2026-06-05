package br.uema.sistemafinanceiro.view;

import br.uema.sistemafinanceiro.model.Conta;
import br.uema.sistemafinanceiro.util.DateUtil;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

import java.text.NumberFormat;
import java.util.Locale;

public class DashboardView {
    private final VBox root = new VBox(22);
    private final Label totalFuncionarios = new Label("0");
    private final Label totalContas = new Label("0");
    private final Label contasPendentes = new Label("0");
    private final Label valorPendente = new Label("R$ 0,00");
    private final Label proximosVencimentos = new Label("0");
    private final Label emptyState = new Label("Nenhum vencimento pendente nos proximos 7 dias.");
    private final TableView<Conta> tabelaVencimentos = new TableView<>();
    private Runnable onRefresh;

    public DashboardView() {
        build();
    }

    public Parent getRoot() {
        return root;
    }

    public TableView<Conta> getTabelaVencimentos() {
        return tabelaVencimentos;
    }

    public void setOnRefresh(Runnable onRefresh) {
        this.onRefresh = onRefresh;
    }

    public void updateCards(String funcionarios, String contas, String pendentes, String valor, String vencimentos) {
        totalFuncionarios.setText(funcionarios);
        totalContas.setText(contas);
        contasPendentes.setText(pendentes);
        valorPendente.setText(valor);
        proximosVencimentos.setText(vencimentos);
    }

    public void updateEmptyState(boolean empty) {
        emptyState.setVisible(empty);
        emptyState.setManaged(empty);
    }

    private void build() {
        root.setPadding(new Insets(30));
        root.getStyleClass().add("page");

        HBox header = new HBox(18);
        header.setAlignment(Pos.CENTER_LEFT);
        VBox texts = new VBox(4);
        Label title = new Label("Dashboard financeiro");
        title.getStyleClass().add("page-title");
        Label subtitle = new Label("Resumo operacional carregado diretamente do banco SQLite.");
        subtitle.getStyleClass().add("page-subtitle");
        texts.getChildren().addAll(title, subtitle);
        HBox.setHgrow(texts, Priority.ALWAYS);

        Button refresh = new Button("Atualizar");
        refresh.getStyleClass().add("secondary-button");
        refresh.setOnAction(event -> {
            if (onRefresh != null) {
                onRefresh.run();
            }
        });
        header.getChildren().addAll(texts, refresh);

        GridPane cards = new GridPane();
        cards.setHgap(14);
        cards.setVgap(14);
        cards.add(card("Funcionarios", totalFuncionarios, "Pessoas cadastradas"), 0, 0);
        cards.add(card("Contas", totalContas, "Registros financeiros"), 1, 0);
        cards.add(card("Pendentes", contasPendentes, "A pagar"), 2, 0);
        cards.add(card("Valor pendente", valorPendente, "Previsao de saida"), 3, 0);
        cards.add(card("Proximos 7 dias", proximosVencimentos, "Vencimentos"), 4, 0);

        Label tableTitle = new Label("Vencimentos proximos");
        tableTitle.getStyleClass().add("section-title");
        configureTable();
        VBox.setVgrow(tabelaVencimentos, Priority.ALWAYS);
        emptyState.getStyleClass().add("empty-state");

        root.getChildren().addAll(header, cards, tableTitle, emptyState, tabelaVencimentos);
    }

    private VBox card(String title, Label value, String detail) {
        Label titleLabel = new Label(title);
        titleLabel.getStyleClass().add("card-title");
        value.getStyleClass().add("card-value");
        Label detailLabel = new Label(detail);
        detailLabel.getStyleClass().add("card-detail");
        VBox box = new VBox(8, titleLabel, value, detailLabel);
        box.setMinWidth(150);
        box.getStyleClass().add("metric-card");
        return box;
    }

    private void configureTable() {
        tabelaVencimentos.getStyleClass().add("data-table");
        tabelaVencimentos.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_ALL_COLUMNS);

        TableColumn<Conta, String> descricao = new TableColumn<>("Descricao");
        descricao.setCellValueFactory(new PropertyValueFactory<>("descricao"));
        TableColumn<Conta, String> categoria = new TableColumn<>("Categoria");
        categoria.setCellValueFactory(new PropertyValueFactory<>("categoria"));
        TableColumn<Conta, Double> valor = new TableColumn<>("Valor");
        valor.setCellValueFactory(new PropertyValueFactory<>("valor"));
        valor.setCellFactory(col -> currencyCell());
        TableColumn<Conta, String> vencimento = new TableColumn<>("Vencimento");
        vencimento.setCellValueFactory(new PropertyValueFactory<>("vencimento"));
        vencimento.setCellFactory(col -> new TableCell<>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty ? "" : DateUtil.toBrazilian(item));
            }
        });
        TableColumn<Conta, String> status = new TableColumn<>("Status");
        status.setCellValueFactory(new PropertyValueFactory<>("status"));
        status.setCellFactory(col -> new TableCell<>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty ? "" : item);
                getStyleClass().removeAll("status-paid", "status-pending");
                if (!empty && item != null) {
                    getStyleClass().add("Pago".equals(item) ? "status-paid" : "status-pending");
                }
            }
        });

        tabelaVencimentos.getColumns().addAll(descricao, categoria, valor, vencimento, status);
    }

    private TableCell<Conta, Double> currencyCell() {
        NumberFormat format = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));
        return new TableCell<>() {
            @Override
            protected void updateItem(Double item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? "" : format.format(item));
            }
        };
    }
}
