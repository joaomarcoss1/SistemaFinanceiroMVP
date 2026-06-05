package br.uema.sistemafinanceiro.dao;

import br.uema.sistemafinanceiro.database.DatabaseManager;
import br.uema.sistemafinanceiro.model.Usuario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

public class UsuarioDAO {
    public Optional<Usuario> autenticar(String usuario, String senha) {
        String sql = "SELECT id, nome, usuario, senha, perfil FROM usuarios WHERE usuario = ? AND senha = ?";
        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, usuario);
            statement.setString(2, senha);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                return Optional.of(new Usuario(
                        resultSet.getInt("id"),
                        resultSet.getString("nome"),
                        resultSet.getString("usuario"),
                        resultSet.getString("senha"),
                        resultSet.getString("perfil")
                ));
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Erro ao autenticar usuario.", e);
        }
        return Optional.empty();
    }
}
