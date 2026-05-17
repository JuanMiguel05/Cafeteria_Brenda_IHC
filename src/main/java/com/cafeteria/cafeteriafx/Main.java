package com.cafeteria.cafeteriafx;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {
        PantallaLogin login = new PantallaLogin(stage);
        Scene scene = new Scene(login.getVista(), 1200, 800);
        scene.getStylesheets().add(
                getClass().getResource("/estilos.css").toExternalForm()
        );
        stage.setTitle("Sistema de Gestión - Cafetería CUUT");
        stage.setScene(scene);
        stage.setMaximized(true);

        // Guarda las estadisticas automaticamente al cerrar la ventana
        stage.setOnCloseRequest(e -> AppContext.guardarEstadisticas());

        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}