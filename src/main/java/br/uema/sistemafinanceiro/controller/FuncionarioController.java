package br.uema.sistemafinanceiro.controller;

import br.uema.sistemafinanceiro.dao.FuncionarioDAO;
import br.uema.sistemafinanceiro.model.Funcionario;
import br.uema.sistemafinanceiro.util.AlertUtil;
import br.uema.sistemafinanceiro.util.ValidationUtil;
import br.uema.sistemafinanceiro.view.FuncionarioView;
import javafx.collections.FXCollections;

public class FuncionarioController {
    private final FuncionarioDAO dao = new FuncionarioDAO();
    private final FuncionarioView view = new FuncionarioView();
    private Funcionario selecionado;

    public FuncionarioController() {
        configurarEventos();
        listarTodos();
    }

    public FuncionarioView getView() {
        return view;
    }

    private void configurarEventos() {
        view.setOnSalvar(this::salvar);
        view.setOnEditar(this::editar);
        view.setOnExcluir(this::excluir);
        view.setOnLimpar(this::limpar);
        view.setOnPesquisar(this::pesquisar);
        view.setOnListarTodos(this::listarTodos);
        view.getTabela().getSelectionModel().selectedItemProperty().addListener((obs, oldValue, newValue) -> {
            selecionado = newValue;
            if (newValue != null) {
                view.preencherFormulario(newValue);
            }
        });
    }

    private void salvar() {
        Funcionario funcionario = lerFormulario();
        if (funcionario == null) {
            return;
        }
        dao.salvar(funcionario);
        AlertUtil.info("Funcionario cadastrado", "O funcionario foi cadastrado com sucesso.");
        limpar();
        listarTodos();
    }

    private void editar() {
        if (selecionado == null) {
            AlertUtil.warning("Selecione um registro", "Escolha um funcionario na tabela para editar.");
            return;
        }
        Funcionario funcionario = lerFormulario();
        if (funcionario == null) {
            return;
        }
        funcionario.setId(selecionado.getId());
        dao.atualizar(funcionario);
        AlertUtil.info("Funcionario atualizado", "As informacoes foram atualizadas.");
        limpar();
        listarTodos();
    }

    private void excluir() {
        if (selecionado == null) {
            AlertUtil.warning("Selecione um registro", "Escolha um funcionario na tabela para excluir.");
            return;
        }
        if (AlertUtil.confirm("Confirmar exclusao", "Deseja excluir o funcionario selecionado?")) {
            dao.excluir(selecionado.getId());
            limpar();
            listarTodos();
        }
    }

    private void pesquisar() {
        String termo = view.getPesquisa();
        if (ValidationUtil.isBlank(termo)) {
            listarTodos();
        } else {
            view.getTabela().setItems(FXCollections.observableArrayList(dao.pesquisar(termo)));
        }
    }

    private void listarTodos() {
        view.getTabela().setItems(FXCollections.observableArrayList(dao.listarTodos()));
    }

    private void limpar() {
        selecionado = null;
        view.limparFormulario();
        view.getTabela().getSelectionModel().clearSelection();
    }

    private Funcionario lerFormulario() {
        String nome = view.getNome();
        Double salario = ValidationUtil.parseMoney(view.getSalario());

        if (ValidationUtil.isBlank(nome)) {
            AlertUtil.warning("Campo obrigatorio", "Informe o nome do funcionario.");
            return null;
        }
        if (!ValidationUtil.isPositiveMoney(view.getSalario())) {
            AlertUtil.warning("Salario invalido", "Informe um salario numerico valido.");
            return null;
        }

        Funcionario funcionario = new Funcionario();
        funcionario.setNome(nome);
        funcionario.setCpf(view.getCpf());
        funcionario.setCargo(view.getCargo());
        funcionario.setSalario(salario);
        funcionario.setTelefone(view.getTelefone());
        return funcionario;
    }
}
