package br.uema.sistemafinanceiro.view;

import br.uema.sistemafinanceiro.model.Conta;
import br.uema.sistemafinanceiro.util.DateUtil;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

import java.text.NumberFormat;
import java.time.LocalDate;
import java.util.Locale;

public class ContaView {
    private final VBox root = new VBox(18);
    private final TextField descricao = new TextField();
    private final TextField categoria = new TextField();
    private final TextField valor = new TextField();
    private final DatePicker vencimento = new DatePicker();
    private final ComboBox<String> status = new ComboBox<>();
    private final TextArea observacao = new TextArea();
    private final TextField pesquisa = new TextField();
    private final TableView<Conta> tabela = new TableView<>();
    private Runnable onSalvar;
    private Runnable onEditar;
    private Runnable onExcluir;
    private Runnable onLimpar;
    private Runnable onPesquisar;
    private Runnable onListarTodos;

    public ContaView() {
        build();
    }

    public Parent getRoot() {
        return root;
    }

    public TableView<Conta> getTabela() {
        return tabela;
    }

    public String getDescricao() {
        return descricao.getText().trim();
    }

    public String getCategoria() {
        return categoria.getText().trim();
    }

    public String getValor() {
        return valor.getText().trim();
    }

    public LocalDate getVencimento() {
        return vencimento.getValue();
    }

    public String getStatus() {
        return status.getValue() == null ? "Pendente" : status.getValue();
    }

    public String getObservacao() {
        return observacao.getText().trim();
    }

    public String getPesquisa() {
        return pesquisa.getText().trim();
    }

    public void setOnSalvar(Runnable onSalvar) {
        this.onSalvar = onSalvar;
    }

    public void setOnEditar(Runnable onEditar) {
        this.onEditar = onEditar;
    }

    public void setOnExcluir(Runnable onExcluir) {
        this.onExcluir = onExcluir;
    }

    public void setOnLimpar(Runnable onLimpar) {
        this.onLimpar = onLimpar;
    }

    public void setOnPesquisar(Runnable onPesquisar) {
        this.onPesquisar = onPesquisar;
    }

    public void setOnListarTodos(Runnable onListarTodos) {
        this.onListarTodos = onListarTodos;
    }

    public void preencherFormulario(Conta conta) {
        descricao.setText(conta.getDescricao());
        categoria.setText(conta.getCategoria());
        valor.setText(String.format(Locale.US, "%.2f", conta.getValor()));
        vencimento.setValue(DateUtil.fromDatabase(conta.getVencimento()));
        status.setValue(conta.getStatus());
        observacao.setText(conta.getObservacao());
    }

    public void limparFormulario() {
        descricao.clear();
        categoria.clear();
        valor.clear();
        vencimento.setValue(null);
        status.setValue("Pendente");
        observacao.clear();
    }

    private void build() {
        root.setPadding(new Insets(30));
        root.getStyleClass().add("page");

        Label title = new Label("Contas a pagar");
        title.getStyleClass().add("page-title");
        Label subtitle = new Label("Controle de despesas, status de pagamento e vencimentos.");
        subtitle.getStyleClass().add("page-subtitle");

        status.getItems().addAll("Pendente", "Pago");
        status.setValue("Pendente");
        observacao.setPrefRowCount(2);

        GridPane form = new GridPane();
        form.setHgap(12);
        form.setVgap(12);
        form.getStyleClass().add("form-panel");
        addField(form, "Descricao", descricao, 0, 0);
        addField(form, "Categoria", categoria, 1, 0);
        addField(form, "Valor", valor, 2, 0);
        addField(form, "Vencimento", vencimento, 0, 1);
        addField(form, "Status", status, 1, 1);
        addField(form, "Observacao", observacao, 2, 1);

        HBox buttons = new HBox(10,
                actionButton("Cadastrar", "primary-button", () -> onSalvar),
                actionButton("Editar", "secondary-button", () -> onEditar),
                actionButton("Excluir", "danger-button", () -> onExcluir),
                actionButton("Limpar", "ghost-button", () -> onLimpar)
        );
        buttons.setAlignment(Pos.CENTER_LEFT);

        HBox search = new HBox(10);
        search.setAlignment(Pos.CENTER_LEFT);
        pesquisa.setPromptText("Pesquisar por descricao ou categoria");
        pesquisa.getStyleClass().add("input");
        HBox.setHgrow(pesquisa, Priority.ALWAYS);
        Button pesquisarButton = new Button("Pesquisar");
        pesquisarButton.getStyleClass().add("secondary-button");
        pesquisarButton.setOnAction(event -> run(onPesquisar));
        Button listarButton = new Button("Listar todas");
        listarButton.getStyleClass().add("ghost-button");
        listarButton.setOnAction(event -> run(onListarTodos));
        search.getChildren().addAll(pesquisa, pesquisarButton, listarButton);

        configureTable();
        VBox.setVgrow(tabela, Priority.ALWAYS);
        root.getChildren().addAll(title, subtitle, form, buttons, search, tabela);
    }

    private void addField(GridPane form, String label, javafx.scene.Node field, int col, int row) {
        VBox box = new VBox(6);
        Label l = new Label(label);
        l.getStyleClass().add("field-label");
        field.getStyleClass().add("input");
        box.getChildren().addAll(l, field);
        form.add(box, col, row);
        GridPane.setHgrow(box, Priority.ALWAYS);
    }

    private Button actionButton(String text, String cssClass, java.util.function.Supplier<Runnable> action) {
        Button button = new Button(text);
        button.getStyleClass().add(cssClass);
        button.setOnAction(event -> run(action.get()));
        return button;
    }

    private void run(Runnable action) {
        if (action != null) {
            action.run();
        }
    }

    private void configureTable() {
        tabela.getStyleClass().add("data-table");
        tabela.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_ALL_COLUMNS);

        TableColumn<Conta, Integer> id = new TableColumn<>("ID");
        id.setCellValueFactory(new PropertyValueFactory<>("id"));
        TableColumn<Conta, String> descricaoCol = new TableColumn<>("Descricao");
        descricaoCol.setCellValueFactory(new PropertyValueFactory<>("descricao"));
        TableColumn<Conta, String> categoriaCol = new TableColumn<>("Categoria");
        categoriaCol.setCellValueFactory(new PropertyValueFactory<>("categoria"));
        TableColumn<Conta, Double> valorCol = new TableColumn<>("Valor");
        valorCol.setCellValueFactory(new PropertyValueFactory<>("valor"));
        valorCol.setCellFactory(col -> currencyCell());
        TableColumn<Conta, String> vencimentoCol = new TableColumn<>("Vencimento");
        vencimentoCol.setCellValueFactory(new PropertyValueFactory<>("vencimento"));
        vencimentoCol.setCellFactory(col -> new TableCell<>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty ? "" : DateUtil.toBrazilian(item));
            }
        });
        TableColumn<Conta, String> statusCol = new TableColumn<>("Status");
        statusCol.setCellValueFactory(new PropertyValueFactory<>("status"));
        statusCol.setCellFactory(col -> new TableCell<>() {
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
        TableColumn<Conta, String> obsCol = new TableColumn<>("Observacao");
        obsCol.setCellValueFactory(new PropertyValueFactory<>("observacao"));

        tabela.getColumns().addAll(id, descricaoCol, categoriaCol, valorCol, vencimentoCol, statusCol, obsCol);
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
