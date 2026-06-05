package br.uema.sistemafinanceiro.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseManager {
    private static final String DB_URL = "jdbc:sqlite:controle_financeiro.db";

    private DatabaseManager() {
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL);
    }

    public static void initializeDatabase() {
        try (Connection connection = getConnection(); Statement statement = connection.createStatement()) {
            statement.execute("""
                    CREATE TABLE IF NOT EXISTS usuarios (
                        id INTEGER PRIMARY KEY AUTOINCREMENT,
                        nome TEXT,
                        usuario TEXT UNIQUE,
                        senha TEXT,
                        perfil TEXT
                    )
                    """);

            statement.execute("""
                    CREATE TABLE IF NOT EXISTS funcionarios (
                        id INTEGER PRIMARY KEY AUTOINCREMENT,
                        nome TEXT NOT NULL,
                        cpf TEXT,
                        cargo TEXT,
                        salario REAL,
                        telefone TEXT,
                        dataCadastro TEXT
                    )
                    """);

            statement.execute("""
                    CREATE TABLE IF NOT EXISTS contas (
                        id INTEGER PRIMARY KEY AUTOINCREMENT,
                        descricao TEXT NOT NULL,
                        categoria TEXT,
                        valor REAL,
                        vencimento TEXT,
                        status TEXT,
                        observacao TEXT,
                        dataCadastro TEXT
                    )
                    """);

            statement.execute("""
                    INSERT OR IGNORE INTO usuarios (id, nome, usuario, senha, perfil)
                    VALUES (1, 'Administrador', 'admin', '123456', 'Administrador')
                    """);
        } catch (SQLException e) {
            throw new IllegalStateException("Erro ao inicializar o banco de dados SQLite.", e);
        }
    }
}
