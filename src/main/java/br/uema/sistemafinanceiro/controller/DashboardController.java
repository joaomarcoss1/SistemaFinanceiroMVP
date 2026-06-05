package br.uema.sistemafinanceiro.controller;

import br.uema.sistemafinanceiro.dao.ContaDAO;
import br.uema.sistemafinanceiro.dao.FuncionarioDAO;
import br.uema.sistemafinanceiro.model.Conta;
import br.uema.sistemafinanceiro.view.DashboardView;
import javafx.collections.FXCollections;

import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class DashboardController {
    private final FuncionarioDAO funcionarioDAO = new FuncionarioDAO();
    private final ContaDAO contaDAO = new ContaDAO();
    private final DashboardView view = new DashboardView();
    private final NumberFormat currency = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));

    public DashboardController() {
        view.setOnRefresh(this::carregarDados);
        carregarDados();
    }

    public DashboardView getView() {
        return view;
    }

    public void carregarDados() {
        List<Conta> vencimentos = contaDAO.listarVencimentosProximos(7);
        view.updateCards(
                String.valueOf(funcionarioDAO.contar()),
                String.valueOf(contaDAO.contarTodas()),
                String.valueOf(contaDAO.contarPendentes()),
                currency.format(contaDAO.somarPendentes()),
                String.valueOf(vencimentos.size())
        );
        view.getTabelaVencimentos().setItems(FXCollections.observableArrayList(vencimentos));
        view.updateEmptyState(vencimentos.isEmpty());
    }
}
