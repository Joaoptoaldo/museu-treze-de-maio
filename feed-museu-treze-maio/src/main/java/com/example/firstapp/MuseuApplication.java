package com.example.firstapp;

import com.example.firstapp.dao.UsuarioDAO;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.SQLException;

public class MuseuApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        // Cria o administrador via código (admin@museu.com / admin123) se ainda não houver usuários
        try {
            new UsuarioDAO().criarAdminPadrao();
        } catch (SQLException e) {
            // Avisa o usuário e segue para a tela de login, sem encerrar a aplicação (RNF10)
            Alert alerta = new Alert(Alert.AlertType.ERROR);
            alerta.setTitle("Banco de dados");
            alerta.setHeaderText("Não foi possível conectar ao banco de dados");
            alerta.setContentText(e.getMessage());
            alerta.showAndWait();
        }

        FXMLLoader fxml = new FXMLLoader(
                MuseuApplication.class.getResource("/com/example/firstapp/view/LoginView.fxml")
        );
        Scene scene = new Scene(fxml.load());
        stage.setTitle("Login");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
