package br.uema.sistemafinanceiro.dao;

import br.uema.sistemafinanceiro.database.DatabaseManager;
import br.uema.sistemafinanceiro.model.Funcionario;
import br.uema.sistemafinanceiro.util.DateUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class FuncionarioDAO {
    public void salvar(Funcionario funcionario) {
        String sql = """
                INSERT INTO funcionarios (nome, cpf, cargo, salario, telefone, dataCadastro)
                VALUES (?, ?, ?, ?, ?, ?)
                """;
        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, funcionario.getNome());
            statement.setString(2, funcionario.getCpf());
            statement.setString(3, funcionario.getCargo());
            statement.setDouble(4, funcionario.getSalario());
            statement.setString(5, funcionario.getTelefone());
            statement.setString(6, DateUtil.today());
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new IllegalStateException("Erro ao salvar funcionario.", e);
        }
    }

    public void atualizar(Funcionario funcionario) {
        String sql = """
                UPDATE funcionarios
                SET nome = ?, cpf = ?, cargo = ?, salario = ?, telefone = ?
                WHERE id = ?
                """;
        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, funcionario.getNome());
            statement.setString(2, funcionario.getCpf());
            statement.setString(3, funcionario.getCargo());
            statement.setDouble(4, funcionario.getSalario());
            statement.setString(5, funcionario.getTelefone());
            statement.setInt(6, funcionario.getId());
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new IllegalStateException("Erro ao atualizar funcionario.", e);
        }
    }

    public void excluir(int id) {
        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement = connection.prepareStatement("DELETE FROM funcionarios WHERE id = ?")) {
            statement.setInt(1, id);
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new IllegalStateException("Erro ao excluir funcionario.", e);
        }
    }

    public List<Funcionario> listarTodos() {
        String sql = "SELECT id, nome, cpf, cargo, salario, telefone, dataCadastro FROM funcionarios ORDER BY nome";
        try (Connection connection = DatabaseManager.getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {
            return mapList(resultSet);
        } catch (SQLException e) {
            throw new IllegalStateException("Erro ao listar funcionarios.", e);
        }
    }

    public List<Funcionario> pesquisar(String termo) {
        String sql = """
                SELECT id, nome, cpf, cargo, salario, telefone, dataCadastro
                FROM funcionarios
                WHERE LOWER(nome) LIKE ? OR LOWER(cargo) LIKE ?
                ORDER BY nome
                """;
        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            String like = "%" + termo.toLowerCase() + "%";
            statement.setString(1, like);
            statement.setString(2, like);
            ResultSet resultSet = statement.executeQuery();
            return mapList(resultSet);
        } catch (SQLException e) {
            throw new IllegalStateException("Erro ao pesquisar funcionarios.", e);
        }
    }

    public int contar() {
        try (Connection connection = DatabaseManager.getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery("SELECT COUNT(*) AS total FROM funcionarios")) {
            return resultSet.next() ? resultSet.getInt("total") : 0;
        } catch (SQLException e) {
            throw new IllegalStateException("Erro ao contar funcionarios.", e);
        }
    }

    private List<Funcionario> mapList(ResultSet resultSet) throws SQLException {
        List<Funcionario> funcionarios = new ArrayList<>();
        while (resultSet.next()) {
            funcionarios.add(new Funcionario(
                    resultSet.getInt("id"),
                    resultSet.getString("nome"),
                    resultSet.getString("cpf"),
                    resultSet.getString("cargo"),
                    resultSet.getDouble("salario"),
                    resultSet.getString("telefone"),
                    resultSet.getString("dataCadastro")
            ));
        }
        return funcionarios;
    }
}
