package com.example.firstapp.controller;

import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;

import com.example.firstapp.dao.UsuarioDAO;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class CadastroController {

    @FXML private TextField txtNome;
    @FXML private TextField txtEmail;
    @FXML private PasswordField txtSenha;
    @FXML private PasswordField txtConfirmarSenha;

    private final UsuarioDAO dao = new UsuarioDAO();

    @FXML
    private void onCadastrar() {
        try {
            String nome = txtNome.getText() == null
                    ? "" : txtNome.getText().trim();

            String email = txtEmail.getText() == null
                    ? "" : txtEmail.getText().trim();

            String senha = txtSenha.getText() == null
                    ? "" : txtSenha.getText();

            String confirmarSenha = txtConfirmarSenha.getText() == null
                    ? "" : txtConfirmarSenha.getText();

            validar(nome, email, senha, confirmarSenha);

            dao.cadastrarLeitor(nome, email, senha);

            showInfo(
                    "Cadastro realizado",
                    "Sua conta foi criada com sucesso! Você já pode fazer login."
            );

            fecharJanela();

        } catch (IllegalArgumentException e) {
            showError("Validação", e.getMessage());

        } catch (SQLIntegrityConstraintViolationException e) {
            showError(
                    "Cadastro",
                    "Este e-mail já está cadastrado. Utilize outro endereço."
            );

        } catch (SQLException e) {
            showError("Banco de dados", "Não foi possível realizar o cadastro.");
        }
    }

    private void validar(
            String nome,
            String email,
            String senha,
            String confirmarSenha
    ) {
        if (nome.isEmpty()) {
            throw new IllegalArgumentException("Nome é obrigatório.");
        }

        if (nome.length() > 100) {
            throw new IllegalArgumentException(
                    "Nome deve ter no máximo 100 caracteres."
            );
        }

        if (!email.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
            throw new IllegalArgumentException("Informe um e-mail válido.");
        }

        if (senha.length() < 6) {
            throw new IllegalArgumentException(
                    "Senha deve ter pelo menos 6 caracteres."
            );
        }

        if (!senha.equals(confirmarSenha)) {
            throw new IllegalArgumentException("As senhas não conferem.");
        }
    }

    @FXML
    private void onVoltar() {
        fecharJanela();
    }

    private void fecharJanela() {
        Stage stage = (Stage) txtNome.getScene().getWindow();
        stage.close();
    }

    private void showError(String title, String msg) {
        Alert a = new Alert(Alert.AlertType.ERROR);
        a.setTitle(title);
        a.setHeaderText(title);
        a.setContentText(msg);
        a.showAndWait();
    }

    private void showInfo(String title, String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setTitle(title);
        a.setHeaderText(title);
        a.setContentText(msg);
        a.showAndWait();
    }
}