package com.example.firstapp.db;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class Db {

    private static final String CONFIG_FILE = "db.properties";

    public static Connection getConnection() throws SQLException {

        String url;
        String user;
        String password;

        try {
            Properties properties = loadProperties();

            url = getRequiredValue(properties, "db.url", "DB_URL");
            user = getRequiredValue(properties, "db.user", "DB_USER");
            password = getPassword(properties);

        } catch (IllegalStateException e) {
            // Configuração ausente ou ilegível vira SQLException, para que as telas
            // mostrem o aviso ao usuário em vez de encerrar a aplicação (RNF10).
            throw new SQLException(
                    e.getMessage() + ". Verifique o arquivo db.properties.", e
            );
        }

        return DriverManager.getConnection(url, user, password);
    }

    private static Properties loadProperties() {

        Properties properties = new Properties();

        try (InputStream input = Db.class.getClassLoader()
                .getResourceAsStream(CONFIG_FILE)) {

            if (input != null) {
                properties.load(input);
            }

        } catch (IOException e) {
            throw new IllegalStateException(
                    "Erro ao carregar a configuração do banco de dados.", e
            );
        }

        return properties;
    }

    private static String getRequiredValue(
            Properties properties,
            String propertyName,
            String environmentName
    ) {

        String value = System.getenv(environmentName);

        if (value == null) {
            value = properties.getProperty(propertyName);
        }

        if (value == null || value.isBlank()) {
            throw new IllegalStateException(
                    "Configuração ausente: " + environmentName
                            + " ou " + propertyName
            );
        }

        return value.trim();
    }

    private static String getPassword(Properties properties) {

        String password = System.getenv("DB_PASSWORD");

        if (password != null) {
            return password;
        }

        return properties.getProperty("db.password", "");
    }
}
