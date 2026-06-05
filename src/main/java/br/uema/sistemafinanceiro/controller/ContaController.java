package br.uema.sistemafinanceiro.controller;

import br.uema.sistemafinanceiro.dao.ContaDAO;
import br.uema.sistemafinanceiro.model.Conta;
import br.uema.sistemafinanceiro.util.AlertUtil;
import br.uema.sistemafinanceiro.util.DateUtil;
import br.uema.sistemafinanceiro.util.ValidationUtil;
import br.uema.sistemafinanceiro.view.ContaView;
import javafx.collections.FXCollections;

public class ContaController {
    private final ContaDAO dao = new ContaDAO();
    private final ContaView view = new ContaView();
    private Conta selecionada;

    public ContaController() {
        configurarEventos();
        listarTodas();
    }

    public ContaView getView() {
        return view;
    }

    private void configurarEventos() {
        view.setOnSalvar(this::salvar);
        view.setOnEditar(this::editar);
        view.setOnExcluir(this::excluir);
        view.setOnLimpar(this::limpar);
        view.setOnPesquisar(this::pesquisar);
        view.setOnListarTodos(this::listarTodas);
        view.getTabela().getSelectionModel().selectedItemProperty().addListener((obs, oldValue, newValue) -> {
            selecionada = newValue;
            if (newValue != null) {
                view.preencherFormulario(newValue);
            }
        });
    }

    private void salvar() {
        Conta conta = lerFormulario();
        if (conta == null) {
            return;
        }
        dao.salvar(conta);
        AlertUtil.info("Conta cadastrada", "A conta foi cadastrada com sucesso.");
        limpar();
        listarTodas();
    }

    private void editar() {
        if (selecionada == null) {
            AlertUtil.warning("Selecione um registro", "Escolha uma conta na tabela para editar.");
            return;
        }
        Conta conta = lerFormulario();
        if (conta == null) {
            return;
        }
        conta.setId(selecionada.getId());
        dao.atualizar(conta);
        AlertUtil.info("Conta atualizada", "As informacoes foram atualizadas.");
        limpar();
        listarTodas();
    }

    private void excluir() {
        if (selecionada == null) {
            AlertUtil.warning("Selecione um registro", "Escolha uma conta na tabela para excluir.");
            return;
        }
        if (AlertUtil.confirm("Confirmar exclusao", "Deseja excluir a conta selecionada?")) {
            dao.excluir(selecionada.getId());
            limpar();
            listarTodas();
        }
    }

    private void pesquisar() {
        String termo = view.getPesquisa();
        if (ValidationUtil.isBlank(termo)) {
            listarTodas();
        } else {
            view.getTabela().setItems(FXCollections.observableArrayList(dao.pesquisar(termo)));
        }
    }

    private void listarTodas() {
        view.getTabela().setItems(FXCollections.observableArrayList(dao.listarTodas()));
    }

    private void limpar() {
        selecionada = null;
        view.limparFormulario();
        view.getTabela().getSelectionModel().clearSelection();
    }

    private Conta lerFormulario() {
        String descricao = view.getDescricao();
        Double valor = ValidationUtil.parseMoney(view.getValor());

        if (ValidationUtil.isBlank(descricao)) {
            AlertUtil.warning("Campo obrigatorio", "Informe a descricao da conta.");
            return null;
        }
        if (!ValidationUtil.isPositiveMoney(view.getValor())) {
            AlertUtil.warning("Valor invalido", "Informe um valor numerico valido.");
            return null;
        }
        if (view.getVencimento() == null) {
            AlertUtil.warning("Data obrigatoria", "Informe uma data de vencimento valida.");
            return null;
        }

        Conta conta = new Conta();
        conta.setDescricao(descricao);
        conta.setCategoria(view.getCategoria());
        conta.setValor(valor);
        conta.setVencimento(DateUtil.toDatabase(view.getVencimento()));
        conta.setStatus(view.getStatus());
        conta.setObservacao(view.getObservacao());
        return conta;
    }
}
