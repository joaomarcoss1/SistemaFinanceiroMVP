package br.uema.sistemafinanceiro.view;

import br.uema.sistemafinanceiro.model.Funcionario;
import br.uema.sistemafinanceiro.util.DateUtil;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

import java.text.NumberFormat;
import java.util.Locale;

public class FuncionarioView {
    private final VBox root = new VBox(18);
    private final TextField nome = new TextField();
    private final TextField cpf = new TextField();
    private final TextField cargo = new TextField();
    private final TextField salario = new TextField();
    private final TextField telefone = new TextField();
    private final TextField pesquisa = new TextField();
    private final TableView<Funcionario> tabela = new TableView<>();
    private Runnable onSalvar;
    private Runnable onEditar;
    private Runnable onExcluir;
    private Runnable onLimpar;
    private Runnable onPesquisar;
    private Runnable onListarTodos;

    public FuncionarioView() {
        build();
    }

    public Parent getRoot() {
        return root;
    }

    public TableView<Funcionario> getTabela() {
        return tabela;
    }

    public String getNome() {
        return nome.getText().trim();
    }

    public String getCpf() {
        return cpf.getText().trim();
    }

    public String getCargo() {
        return cargo.getText().trim();
    }

    public String getSalario() {
        return salario.getText().trim();
    }

    public String getTelefone() {
        return telefone.getText().trim();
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

    public void preencherFormulario(Funcionario funcionario) {
        nome.setText(funcionario.getNome());
        cpf.setText(funcionario.getCpf());
        cargo.setText(funcionario.getCargo());
        salario.setText(String.format(Locale.US, "%.2f", funcionario.getSalario()));
        telefone.setText(funcionario.getTelefone());
    }

    public void limparFormulario() {
        nome.clear();
        cpf.clear();
        cargo.clear();
        salario.clear();
        telefone.clear();
    }

    private void build() {
        root.setPadding(new Insets(30));
        root.getStyleClass().add("page");

        Label title = new Label("Funcionarios");
        title.getStyleClass().add("page-title");
        Label subtitle = new Label("Cadastro, consulta e manutencao dos profissionais da organizacao.");
        subtitle.getStyleClass().add("page-subtitle");

        GridPane form = new GridPane();
        form.setHgap(12);
        form.setVgap(12);
        form.getStyleClass().add("form-panel");
        addField(form, "Nome", nome, 0, 0);
        addField(form, "CPF", cpf, 1, 0);
        addField(form, "Cargo", cargo, 2, 0);
        addField(form, "Salario", salario, 0, 1);
        addField(form, "Telefone", telefone, 1, 1);

        HBox buttons = new HBox(10,
                actionButton("Cadastrar", "primary-button", () -> onSalvar),
                actionButton("Editar", "secondary-button", () -> onEditar),
                actionButton("Excluir", "danger-button", () -> onExcluir),
                actionButton("Limpar", "ghost-button", () -> onLimpar)
        );
        buttons.setAlignment(Pos.CENTER_LEFT);

        HBox search = new HBox(10);
        search.setAlignment(Pos.CENTER_LEFT);
        pesquisa.setPromptText("Pesquisar por nome ou cargo");
        pesquisa.getStyleClass().add("input");
        HBox.setHgrow(pesquisa, Priority.ALWAYS);
        Button pesquisarButton = new Button("Pesquisar");
        pesquisarButton.getStyleClass().add("secondary-button");
        pesquisarButton.setOnAction(event -> run(onPesquisar));
        Button listarButton = new Button("Listar todos");
        listarButton.getStyleClass().add("ghost-button");
        listarButton.setOnAction(event -> run(onListarTodos));
        search.getChildren().addAll(pesquisa, pesquisarButton, listarButton);

        configureTable();
        VBox.setVgrow(tabela, Priority.ALWAYS);
        root.getChildren().addAll(title, subtitle, form, buttons, search, tabela);
    }

    private void addField(GridPane form, String label, TextField field, int col, int row) {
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

        TableColumn<Funcionario, Integer> id = new TableColumn<>("ID");
        id.setCellValueFactory(new PropertyValueFactory<>("id"));
        TableColumn<Funcionario, String> nomeCol = new TableColumn<>("Nome");
        nomeCol.setCellValueFactory(new PropertyValueFactory<>("nome"));
        TableColumn<Funcionario, String> cpfCol = new TableColumn<>("CPF");
        cpfCol.setCellValueFactory(new PropertyValueFactory<>("cpf"));
        TableColumn<Funcionario, String> cargoCol = new TableColumn<>("Cargo");
        cargoCol.setCellValueFactory(new PropertyValueFactory<>("cargo"));
        TableColumn<Funcionario, Double> salarioCol = new TableColumn<>("Salario");
        salarioCol.setCellValueFactory(new PropertyValueFactory<>("salario"));
        salarioCol.setCellFactory(col -> currencyCell());
        TableColumn<Funcionario, String> telefoneCol = new TableColumn<>("Telefone");
        telefoneCol.setCellValueFactory(new PropertyValueFactory<>("telefone"));
        TableColumn<Funcionario, String> dataCol = new TableColumn<>("Cadastro");
        dataCol.setCellValueFactory(new PropertyValueFactory<>("dataCadastro"));
        dataCol.setCellFactory(col -> new TableCell<>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty ? "" : DateUtil.toBrazilian(item));
            }
        });

        tabela.getColumns().addAll(id, nomeCol, cpfCol, cargoCol, salarioCol, telefoneCol, dataCol);
    }

    private TableCell<Funcionario, Double> currencyCell() {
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
