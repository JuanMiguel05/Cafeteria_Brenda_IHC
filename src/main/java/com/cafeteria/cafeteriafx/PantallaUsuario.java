package com.cafeteria.cafeteriafx;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.util.ArrayList;
import java.util.List;

public class PantallaUsuario {

    private final Stage stage;
    private final Estadisticas estadisticas;
    private final BorderPane vista;
    private Button btnPedido;
    private FlowPane gridProductos;
    private Label lblSeccion;
    public final List<Producto> carrito = new ArrayList<>();

    public PantallaUsuario(Stage stage, Estadisticas estadisticas) {
        this.stage        = stage;
        this.estadisticas = estadisticas;
        this.vista        = new BorderPane();
        construir();
    }

    private void construir() {
        vista.setStyle("-fx-background-color: #0d0602;");
        vista.setTop(construirTop());
        vista.setCenter(construirCentro());
        irACafe();
    }

    private VBox construirTop() {
        VBox top = new VBox();

        // Header
        HBox header = new HBox();
        header.getStyleClass().add("header");
        header.setAlignment(Pos.CENTER_LEFT);

        Label titulo = new Label("Cafetería CUUT");
        titulo.getStyleClass().add("header-titulo");

        Region espaciador = new Region();
        HBox.setHgrow(espaciador, Priority.ALWAYS);

        Button btnSalir = new Button("← Salir");
        btnSalir.setStyle(
                "-fx-background-color: linear-gradient(to right, #c0392b, #e74c3c); " +
                        "-fx-text-fill: white; " +
                        "-fx-font-size: 12px; " +
                        "-fx-font-weight: bold; " +
                        "-fx-cursor: hand; " +
                        "-fx-padding: 8 20 8 20; " +
                        "-fx-background-radius: 50px; " +
                        "-fx-border-color: transparent; " +
                        "-fx-effect: dropshadow(gaussian, rgba(192,57,43,0.5), 10, 0, 0, 3);");
        btnSalir.setOnMouseEntered(e -> btnSalir.setStyle(
                "-fx-background-color: linear-gradient(to right, #e74c3c, #c0392b); " +
                        "-fx-text-fill: white; " +
                        "-fx-font-size: 12px; " +
                        "-fx-font-weight: bold; " +
                        "-fx-cursor: hand; " +
                        "-fx-padding: 8 20 8 20; " +
                        "-fx-background-radius: 50px; " +
                        "-fx-border-color: transparent; " +
                        "-fx-effect: dropshadow(gaussian, rgba(192,57,43,0.8), 15, 0, 0, 5);"));
        btnSalir.setOnMouseExited(e -> btnSalir.setStyle(
                "-fx-background-color: linear-gradient(to right, #c0392b, #e74c3c); " +
                        "-fx-text-fill: white; " +
                        "-fx-font-size: 12px; " +
                        "-fx-font-weight: bold; " +
                        "-fx-cursor: hand; " +
                        "-fx-padding: 8 20 8 20; " +
                        "-fx-background-radius: 50px; " +
                        "-fx-border-color: transparent; " +
                        "-fx-effect: dropshadow(gaussian, rgba(192,57,43,0.5), 10, 0, 0, 3);"));
        btnSalir.setOnAction(e -> irALogin());

        btnPedido = new Button("  Mi Pedido");
        btnPedido.getStyleClass().add("btn-pedido");
        btnPedido.setOnAction(e -> irAPedido());

        header.getChildren().addAll(titulo, espaciador, btnSalir, btnPedido);
        HBox.setMargin(btnSalir,  new Insets(0, 8, 0, 0));
        HBox.setMargin(btnPedido, new Insets(0, 0, 0, 8));

        // Barra categorías
        HBox barra = new HBox(4);
        barra.getStyleClass().add("barra-cats");
        barra.setAlignment(Pos.CENTER_LEFT);

        agregarBtnCat(barra, "Café",            "#ffb77b", "CAFE");
        agregarBtnCat(barra, "Té",              "#b87030", "TE");
        agregarBtnCat(barra, "Postres",         "#d080a0", "POSTRES");
        agregarBtnCat(barra, "Desayunos",       "#8dd888", "DESAYUNOS");
        agregarBtnCat(barra, "Recomendaciones", "#ffb77b", "RECOMENDACIONES");

        Region esp2 = new Region();
        HBox.setHgrow(esp2, Priority.ALWAYS);

        lblSeccion = new Label("");
        lblSeccion.setStyle("-fx-text-fill: #a18d7e; -fx-font-size: 11px;");
        barra.getChildren().addAll(esp2, lblSeccion);
        HBox.setMargin(lblSeccion, new Insets(0, 8, 0, 0));

        top.getChildren().addAll(header, barra);
        return top;
    }

    private void agregarBtnCat(HBox parent, String texto, String color, String comando) {
        Button btn = new Button(texto);
        btn.getStyleClass().add("btn-categoria");
        btn.setStyle("-fx-text-fill: " + color + ";");
        btn.setOnAction(e -> navegarCategoria(comando));
        parent.getChildren().add(btn);
    }

    private void navegarCategoria(String comando) {
        switch (comando) {
            case "CAFE":            irACafe();            break;
            case "TE":              irATe();              break;
            case "POSTRES":         irAPostres();         break;
            case "DESAYUNOS":       irADesayunos();       break;
            case "RECOMENDACIONES": irARecomendaciones(); break;
        }
    }

    private ScrollPane construirCentro() {
        gridProductos = new FlowPane();
        gridProductos.setHgap(16);
        gridProductos.setVgap(16);
        gridProductos.setPadding(new Insets(20));
        gridProductos.setStyle("-fx-background-color: #0d0602;");

        ScrollPane scroll = new ScrollPane(gridProductos);
        scroll.getStyleClass().add("scroll-pane");
        scroll.setFitToWidth(true);
        scroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scroll.setStyle("-fx-background-color: #0d0602;");
        return scroll;
    }

    public void mostrarSeccion(List<Producto> productos, String titulo, String color) {
        lblSeccion.setText(titulo);
        lblSeccion.setStyle("-fx-text-fill: " + color + "; -fx-font-size: 11px;");
        gridProductos.getChildren().clear();
        for (Producto p : productos) {
            gridProductos.getChildren().add(new TarjetaProducto(p, this));
        }
    }

    public void actualizarContadorMenu() {
        if (carrito.isEmpty()) {
            btnPedido.setText("  Mi Pedido");
        } else {
            btnPedido.setText("  Pedido (" + carrito.size() + ")");
        }
    }

    public void irACafe() {
        mostrarSeccion(Catalogo.getCafes(), "MENÚ DE CAFÉ", "#ffb77b");
    }

    public void irATe() {
        mostrarSeccion(Catalogo.getTes(), "MENÚ DE TÉS", "#b87030");
    }

    public void irAPostres() {
        mostrarSeccion(Catalogo.getPostres(), "MENÚ DE POSTRES", "#d080a0");
    }

    public void irADesayunos() {
        mostrarSeccion(Catalogo.getDesayunos(), "MENÚ DE DESAYUNOS", "#8dd888");
    }

    public void irARecomendaciones() {
        lblSeccion.setText("RECOMENDACIONES DEL DÍA");
        lblSeccion.setStyle("-fx-text-fill: #ffb77b; -fx-font-size: 11px;");
        gridProductos.getChildren().clear();
        for (String[] combo : Catalogo.getCombos()) {
            gridProductos.getChildren().add(new TarjetaCombo(combo, this));
        }
    }

    public void irAPedido() {
        PantallaPedido pedido = new PantallaPedido(stage, this, estadisticas);
        stage.getScene().setRoot(pedido.getVista());
    }

    public void irALogin() {
        PantallaLogin login = new PantallaLogin(stage);
        stage.getScene().setRoot(login.getVista());
    }

    public BorderPane getVista() {
        return vista;
    }

    public Estadisticas getEstadisticas() {
        return estadisticas;
    }
}