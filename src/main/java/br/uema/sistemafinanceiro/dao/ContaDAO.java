package br.uema.sistemafinanceiro.dao;

import br.uema.sistemafinanceiro.database.DatabaseManager;
import br.uema.sistemafinanceiro.model.Conta;
import br.uema.sistemafinanceiro.util.DateUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ContaDAO {
    public void salvar(Conta conta) {
        String sql = """
                INSERT INTO contas (descricao, categoria, valor, vencimento, status, observacao, dataCadastro)
                VALUES (?, ?, ?, ?, ?, ?, ?)
                """;
        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, conta.getDescricao());
            statement.setString(2, conta.getCategoria());
            statement.setDouble(3, conta.getValor());
            statement.setString(4, conta.getVencimento());
            statement.setString(5, conta.getStatus());
            statement.setString(6, conta.getObservacao());
            statement.setString(7, DateUtil.today());
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new IllegalStateException("Erro ao salvar conta.", e);
        }
    }

    public void atualizar(Conta conta) {
        String sql = """
                UPDATE contas
                SET descricao = ?, categoria = ?, valor = ?, vencimento = ?, status = ?, observacao = ?
                WHERE id = ?
                """;
        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, conta.getDescricao());
            statement.setString(2, conta.getCategoria());
            statement.setDouble(3, conta.getValor());
            statement.setString(4, conta.getVencimento());
            statement.setString(5, conta.getStatus());
            statement.setString(6, conta.getObservacao());
            statement.setInt(7, conta.getId());
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new IllegalStateException("Erro ao atualizar conta.", e);
        }
    }

    public void excluir(int id) {
        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement = connection.prepareStatement("DELETE FROM contas WHERE id = ?")) {
            statement.setInt(1, id);
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new IllegalStateException("Erro ao excluir conta.", e);
        }
    }

    public List<Conta> listarTodas() {
        String sql = "SELECT id, descricao, categoria, valor, vencimento, status, observacao, dataCadastro FROM contas ORDER BY vencimento";
        try (Connection connection = DatabaseManager.getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {
            return mapList(resultSet);
        } catch (SQLException e) {
            throw new IllegalStateException("Erro ao listar contas.", e);
        }
    }

    public List<Conta> pesquisar(String termo) {
        String sql = """
                SELECT id, descricao, categoria, valor, vencimento, status, observacao, dataCadastro
                FROM contas
                WHERE LOWER(descricao) LIKE ? OR LOWER(categoria) LIKE ?
                ORDER BY vencimento
                """;
        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            String like = "%" + termo.toLowerCase() + "%";
            statement.setString(1, like);
            statement.setString(2, like);
            ResultSet resultSet = statement.executeQuery();
            return mapList(resultSet);
        } catch (SQLException e) {
            throw new IllegalStateException("Erro ao pesquisar contas.", e);
        }
    }

    public int contarTodas() {
        return count("SELECT COUNT(*) AS total FROM contas");
    }

    public int contarPendentes() {
        return count("SELECT COUNT(*) AS total FROM contas WHERE status = 'Pendente'");
    }

    public double somarPendentes() {
        try (Connection connection = DatabaseManager.getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery("SELECT COALESCE(SUM(valor), 0) AS total FROM contas WHERE status = 'Pendente'")) {
            return resultSet.next() ? resultSet.getDouble("total") : 0;
        } catch (SQLException e) {
            throw new IllegalStateException("Erro ao somar contas pendentes.", e);
        }
    }

    public List<Conta> listarVencimentosProximos(int dias) {
        String sql = """
                SELECT id, descricao, categoria, valor, vencimento, status, observacao, dataCadastro
                FROM contas
                WHERE status = 'Pendente' AND date(vencimento) BETWEEN date(?) AND date(?)
                ORDER BY vencimento
                """;
        LocalDate hoje = LocalDate.now();
        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, hoje.toString());
            statement.setString(2, hoje.plusDays(dias).toString());
            ResultSet resultSet = statement.executeQuery();
            return mapList(resultSet);
        } catch (SQLException e) {
            throw new IllegalStateException("Erro ao listar vencimentos proximos.", e);
        }
    }

    private int count(String sql) {
        try (Connection connection = DatabaseManager.getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {
            return resultSet.next() ? resultSet.getInt("total") : 0;
        } catch (SQLException e) {
            throw new IllegalStateException("Erro ao consultar total de contas.", e);
        }
    }

    private List<Conta> mapList(ResultSet resultSet) throws SQLException {
        List<Conta> contas = new ArrayList<>();
        while (resultSet.next()) {
            contas.add(new Conta(
                    resultSet.getInt("id"),
                    resultSet.getString("descricao"),
                    resultSet.getString("categoria"),
                    resultSet.getDouble("valor"),
                    resultSet.getString("vencimento"),
                    resultSet.getString("status"),
                    resultSet.getString("observacao"),
                    resultSet.getString("dataCadastro")
            ));
        }
        return contas;
    }
}
