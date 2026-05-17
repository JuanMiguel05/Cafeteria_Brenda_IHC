package com.cafeteria.cafeteriafx;

import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class PantallaLogin {

    private final Stage stage;
    private final VBox vista;

    public PantallaLogin(Stage stage) {
        this.stage = stage;
        this.vista = construir();
    }

    private VBox construir() {
        VBox root = new VBox(32);
        root.setAlignment(Pos.CENTER);
        root.getStyleClass().add("login-root");
        root.setPadding(new Insets(60));

        // Título
        Label titulo = new Label("Cafetería CUUT");
        titulo.getStyleClass().add("login-title");

        // Subtítulo
        Label subtitulo = new Label("SISTEMA DE GESTIÓN");
        subtitulo.getStyleClass().add("login-subtitle");

        // Pregunta
        Label pregunta = new Label("¿Cómo deseas ingresar?");
        pregunta.getStyleClass().add("login-pregunta");

        // Fila de tarjetas
        HBox filaRoles = new HBox(40);
        filaRoles.setAlignment(Pos.CENTER);

        VBox cardUsuario = crearCardRol(
                "", "Usuario",
                "Accede para ver el menú del día,\nrealizar órdenes y consultar pedidos.",
                false
        );

        VBox cardAdmin = crearCardRol(
                "", "Administrador",
                "Panel de control para gestión\nde estadísticas y configuración.",
                true
        );

        cardUsuario.setOnMouseClicked(e -> irAUsuario());
        cardAdmin.setOnMouseClicked(e -> irAAdmin());

        filaRoles.getChildren().addAll(cardUsuario, cardAdmin);

        // Botón salir
        // Botón salir
        Button btnSalir = new Button("Salir del Sistema");
        btnSalir.setStyle(
                "-fx-background-color: linear-gradient(to right, #c0392b, #e74c3c); " +
                        "-fx-text-fill: white; " +
                        "-fx-font-size: 14px; " +
                        "-fx-font-weight: bold; " +
                        "-fx-cursor: hand; " +
                        "-fx-padding: 12 40 12 40; " +
                        "-fx-background-radius: 50px; " +
                        "-fx-border-color: transparent; " +
                        "-fx-effect: dropshadow(gaussian, rgba(192,57,43,0.5), 12, 0, 0, 4);");
        btnSalir.setOnMouseEntered(e -> btnSalir.setStyle(
                "-fx-background-color: linear-gradient(to right, #e74c3c, #c0392b); " +
                        "-fx-text-fill: white; " +
                        "-fx-font-size: 14px; " +
                        "-fx-font-weight: bold; " +
                        "-fx-cursor: hand; " +
                        "-fx-padding: 12 40 12 40; " +
                        "-fx-background-radius: 50px; " +
                        "-fx-border-color: transparent; " +
                        "-fx-effect: dropshadow(gaussian, rgba(192,57,43,0.8), 18, 0, 0, 6);"));
        btnSalir.setOnMouseExited(e -> btnSalir.setStyle(
                "-fx-background-color: linear-gradient(to right, #c0392b, #e74c3c); " +
                        "-fx-text-fill: white; " +
                        "-fx-font-size: 14px; " +
                        "-fx-font-weight: bold; " +
                        "-fx-cursor: hand; " +
                        "-fx-padding: 12 40 12 40; " +
                        "-fx-background-radius: 50px; " +
                        "-fx-border-color: transparent; " +
                        "-fx-effect: dropshadow(gaussian, rgba(192,57,43,0.5), 12, 0, 0, 4);"));
        btnSalir.setOnAction(e -> salirSistema());

        // Texto de créditos
        Label creditos = new Label("Desarrollado para la comunidad CUUT © 2024");
        creditos.setStyle("-fx-text-fill: #534438; -fx-font-size: 11px;");

        root.getChildren().addAll(
                titulo, subtitulo, pregunta, filaRoles, btnSalir, creditos);
        return root;
    }

    private VBox crearCardRol(String icono, String titulo,
                              String descripcion, boolean esAdmin) {
        VBox card = new VBox(16);
        card.setAlignment(Pos.CENTER);
        card.setPadding(new Insets(32));
        card.getStyleClass().add("card-rol");
        if (esAdmin) card.getStyleClass().add("card-rol-admin");

        // Círculo con icono
        StackPane circulo = new StackPane();
        circulo.getStyleClass().add(esAdmin ? "card-icono-admin" : "card-icono");
        Label lblIcono = new Label(icono);
        lblIcono.setStyle("-fx-font-size: 28px;");
        circulo.getChildren().add(lblIcono);

        // Título
        Label lblTitulo = new Label(titulo);
        lblTitulo.getStyleClass().add("card-titulo");

        // Descripción
        Label lblDesc = new Label(descripcion);
        lblDesc.getStyleClass().add("card-desc");
        lblDesc.setTextAlignment(javafx.scene.text.TextAlignment.CENTER);

        card.getChildren().addAll(circulo, lblTitulo, lblDesc);
        return card;
    }

    private void irAUsuario() {
        PantallaUsuario usuario = new PantallaUsuario(
                stage, AppContext.getEstadisticas());
        stage.getScene().setRoot(usuario.getVista());
    }

    private void irAAdmin() {
        PantallaAdmin admin = new PantallaAdmin(
                stage, AppContext.getEstadisticas());
        stage.getScene().setRoot(admin.getVista());
    }

    private void salirSistema() {
        AppContext.guardarEstadisticas();
        Platform.exit();
        System.exit(0);
    }

    public VBox getVista() {
        return vista;
    }
}