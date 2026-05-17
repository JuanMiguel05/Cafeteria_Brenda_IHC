package com.cafeteria.cafeteriafx;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class PantallaAdmin {

    private final Stage stage;
    private Estadisticas estadisticas;
    private final BorderPane vista;

    public PantallaAdmin(Stage stage, Estadisticas estadisticas) {
        this.stage        = stage;
        this.estadisticas = estadisticas;
        this.vista        = new BorderPane();
        construir();
    }

    public void actualizar() {
        this.estadisticas = AppContext.getEstadisticas();
        vista.setTop(null);
        vista.setCenter(null);
        construir();
    }

    private void construir() {
        vista.setStyle("-fx-background-color: #1a120a;");

        VBox todo = new VBox();
        todo.setStyle("-fx-background-color: #1a120a;");
        todo.getChildren().addAll(
                construirHeader(),
                construirKPIs(),
                construirFilaCentral()
        );

        ScrollPane scroll = new ScrollPane(todo);
        scroll.setFitToWidth(true);
        scroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scroll.setStyle("-fx-background-color: #1a120a;");
        scroll.getStyleClass().add("scroll-pane");

        vista.setCenter(scroll);
    }

    // ── Header ────────────────────────────────────────────────
    private HBox construirHeader() {
        HBox header = new HBox();
        header.getStyleClass().add("admin-header");
        header.setAlignment(Pos.CENTER_LEFT);
        header.setPrefHeight(64);

        Label titulo = new Label("Panel Administrador");
        titulo.getStyleClass().add("admin-titulo");

        Region esp = new Region();
        HBox.setHgrow(esp, Priority.ALWAYS);

        Label fecha = new Label("CUUT  |  " + obtenerFecha());
        fecha.setStyle("-fx-text-fill: #a18d7e; -fx-font-size: 11px;");

        Button btnSalir = new Button("Salir");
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

        header.getChildren().addAll(titulo, esp, fecha, btnSalir);
        HBox.setMargin(fecha,    new Insets(0, 16, 0, 0));
        HBox.setMargin(btnSalir, new Insets(0, 0,  0, 8));
        return header;
    }

    // ── KPIs ──────────────────────────────────────────────────
    private HBox construirKPIs() {
        HBox fila = new HBox(16);
        fila.setAlignment(Pos.CENTER);
        fila.setPadding(new Insets(24, 24, 0, 24));

        agregarKPI(fila,
                "Ventas hoy",
                String.format("$%,.2f", estadisticas.getVentasHoy()),
                "Total acumulado en la sesión",
                "#8dd888");

        agregarKPI(fila,
                "Pedidos totales",
                String.valueOf(estadisticas.getPedidos()),
                "Ventas completadas hoy",
                "#ffb77b");

        agregarKPI(fila,
                "Ticket promedio",
                String.format("$%.2f", estadisticas.getTicketPromedio()),
                "Promedio por pedido",
                "#8dd888");

        agregarKPI(fila,
                "Más vendido",
                estadisticas.getTopProductoNombre(),
                estadisticas.getTopProductoCantidad() + " unidades",
                "#ffb77b");

        return fila;
    }

    private void agregarKPI(HBox parent, String titulo, String valor,
                            String sub, String colorSub) {
        VBox card = new VBox(6);
        card.getStyleClass().add("kpi-card");
        HBox.setHgrow(card, Priority.ALWAYS);

        Label lblTitulo = new Label(titulo.toUpperCase());
        lblTitulo.getStyleClass().add("kpi-titulo");

        Label lblValor = new Label(valor);
        lblValor.getStyleClass().add("kpi-valor");
        lblValor.setWrapText(true);

        Label lblSub = new Label(sub);
        lblSub.getStyleClass().add("kpi-sub");
        lblSub.setStyle("-fx-text-fill: " + colorSub + "; -fx-font-size: 11px;");

        card.getChildren().addAll(lblTitulo, lblValor, lblSub);
        parent.getChildren().add(card);
    }

    // ── Fila central ──────────────────────────────────────────
    private HBox construirFilaCentral() {
        HBox fila = new HBox(16);
        fila.setPadding(new Insets(24));
        fila.setPrefHeight(450);

        VBox panelIzq = construirTopProductos();
        HBox.setHgrow(panelIzq, Priority.ALWAYS);

        VBox panelDer = construirColumnaDerecha();
        panelDer.setPrefWidth(380);
        panelDer.setMinWidth(380);
        panelDer.setMaxWidth(380);

        fila.getChildren().addAll(panelIzq, panelDer);
        return fila;
    }

    // ── Top productos ─────────────────────────────────────────
    private VBox construirTopProductos() {
        VBox panel = new VBox(12);
        panel.getStyleClass().add("panel-contenido");

        Label titulo = new Label("TOP PRODUCTOS HOY");
        titulo.getStyleClass().add("panel-titulo");
        panel.getChildren().add(titulo);

        Map<String, Integer> conteo = estadisticas.getConteoPorProducto();

        if (conteo.isEmpty()) {
            Label vacio = new Label("No hay ventas registradas todavía.");
            vacio.setStyle(
                    "-fx-text-fill: #a18d7e; -fx-font-style: italic; -fx-font-size: 12px;");
            panel.getChildren().add(vacio);
        } else {
            List<Map.Entry<String, Integer>> entries =
                    new java.util.ArrayList<>(conteo.entrySet());
            entries.sort((a, b) -> b.getValue().compareTo(a.getValue()));

            int maxCant = entries.get(0).getValue();
            int limite  = Math.min(5, entries.size());

            for (int i = 0; i < limite; i++) {
                Map.Entry<String, Integer> entrada = entries.get(i);
                panel.getChildren().add(
                        construirFilaBarra(
                                entrada.getKey(), entrada.getValue(), maxCant));
            }
        }
        return panel;
    }

    private HBox construirFilaBarra(String nombre, int cantidad, int maxCant) {
        HBox fila = new HBox(10);
        fila.setAlignment(Pos.CENTER_LEFT);

        Label lblNombre = new Label(nombre);
        lblNombre.setStyle("-fx-text-fill: #d9c2b2; -fx-font-size: 11px;");
        lblNombre.setPrefWidth(180);
        lblNombre.setMinWidth(180);

        StackPane fondoBarra = new StackPane();
        fondoBarra.setStyle(
                "-fx-background-color: #281e15; -fx-background-radius: 4px;");
        fondoBarra.setPrefSize(260, 14);
        fondoBarra.setMinSize(260, 14);
        fondoBarra.setMaxSize(260, 14);
        fondoBarra.setAlignment(Pos.CENTER_LEFT);

        int anchoBarra = (int) ((cantidad / (double) maxCant) * 260);
        Region barra = new Region();
        barra.setStyle(
                "-fx-background-color: #ffb77b; -fx-background-radius: 4px;");
        barra.setPrefSize(anchoBarra, 14);
        barra.setMinSize(anchoBarra, 14);
        barra.setMaxSize(anchoBarra, 14);
        fondoBarra.getChildren().add(barra);
        StackPane.setAlignment(barra, Pos.CENTER_LEFT);

        Label lblCant = new Label(String.valueOf(cantidad));
        lblCant.setStyle(
                "-fx-text-fill: #f2dfd1; -fx-font-size: 11px; -fx-font-weight: bold;");
        lblCant.setPrefWidth(30);

        fila.getChildren().addAll(lblNombre, fondoBarra, lblCant);
        return fila;
    }

    // ── Columna derecha ───────────────────────────────────────
    private VBox construirColumnaDerecha() {
        VBox panel = new VBox(16);
        panel.getChildren().addAll(
                construirCategorias(),
                construirHistorial()
        );
        return panel;
    }

    // ── Ventas por categoría ──────────────────────────────────
    private VBox construirCategorias() {
        VBox panel = new VBox(12);
        panel.getStyleClass().add("panel-contenido");

        Label titulo = new Label("VENTAS POR CATEGORÍA");
        titulo.getStyleClass().add("panel-titulo");
        panel.getChildren().add(titulo);

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);

        Map<String, Double> cats = estadisticas.getVentasPorCategoria();
        double total = cats.values().stream()
                .mapToDouble(Double::doubleValue).sum();

        agregarTile(grid, "Café",      cats.get("Cafe"),      total, "#ffb77b", "#281e15", 0, 0);
        agregarTile(grid, "Desayunos", cats.get("Desayunos"), total, "#8dd888", "#003208", 0, 1);
        agregarTile(grid, "Postres",   cats.get("Postres"),   total, "#d080a0", "#2a1a1e", 1, 0);
        agregarTile(grid, "Tés",       cats.get("Tes"),       total, "#9090e0", "#1a1a2e", 1, 1);

        panel.getChildren().add(grid);
        return panel;
    }

    private void agregarTile(GridPane grid, String nombre, double monto,
                             double total, String color, String bg,
                             int row, int col) {
        VBox tile = new VBox(6);
        tile.setStyle("-fx-background-color: " + bg +
                "; -fx-background-radius: 8px; -fx-padding: 12px;");
        tile.setPrefSize(160, 80);

        double pct = total > 0 ? (monto / total * 100) : 0.0;

        Label lblNombre = new Label(nombre);
        lblNombre.setStyle("-fx-text-fill: #a18d7e; -fx-font-size: 11px;");

        Label lblMonto = new Label(String.format("$%,.0f", monto));
        lblMonto.setStyle("-fx-text-fill: " + color +
                "; -fx-font-size: 16px; -fx-font-weight: bold;");

        Label lblPct = new Label(String.format("%.1f%%", pct));
        lblPct.setStyle("-fx-text-fill: #a18d7e; -fx-font-size: 10px;");

        tile.getChildren().addAll(lblNombre, lblMonto, lblPct);
        grid.add(tile, col, row);
    }

    // ── Historial ─────────────────────────────────────────────
    private VBox construirHistorial() {
        VBox panel = new VBox(8);
        panel.getStyleClass().add("panel-contenido");
        VBox.setVgrow(panel, Priority.ALWAYS);

        Label titulo = new Label("ÚLTIMOS PEDIDOS");
        titulo.getStyleClass().add("panel-titulo");
        panel.getChildren().add(titulo);

        List<String[]> historial = estadisticas.getHistorial();

        if (historial.isEmpty()) {
            Label vacio = new Label("Aún no hay pedidos en esta sesión.");
            vacio.setStyle(
                    "-fx-text-fill: #a18d7e; -fx-font-style: italic; -fx-font-size: 12px;");
            panel.getChildren().add(vacio);
        } else {
            int inicio = Math.max(0, historial.size() - 10);
            for (int i = historial.size() - 1; i >= inicio; i--) {
                String[] entrada = historial.get(i);
                panel.getChildren().add(
                        construirFilaHistorial(
                                entrada[0], "Pedido " + (i + 1), entrada[1]));
            }
        }
        return panel;
    }

    private HBox construirFilaHistorial(String hora, String nombre, String total) {
        HBox fila = new HBox();
        fila.getStyleClass().add("historial-fila");
        fila.setAlignment(Pos.CENTER_LEFT);

        Label lblHora = new Label(hora);
        lblHora.getStyleClass().add("historial-hora");
        lblHora.setPrefWidth(50);

        Label lblNombre = new Label(nombre);
        lblNombre.getStyleClass().add("historial-nombre");

        Region esp = new Region();
        HBox.setHgrow(esp, Priority.ALWAYS);

        Label lblTotal = new Label(total);
        lblTotal.getStyleClass().add("historial-total");

        fila.getChildren().addAll(lblHora, lblNombre, esp, lblTotal);
        return fila;
    }

    // ── Utilidades ────────────────────────────────────────────
    private String obtenerFecha() {
        LocalDate hoy = LocalDate.now();
        return hoy.getDayOfMonth() + " de " +
                hoy.getMonth().getDisplayName(
                        TextStyle.FULL, new Locale("es", "MX")) +
                ", " + hoy.getYear();
    }

    private void irALogin() {
        PantallaLogin login = new PantallaLogin(stage);
        stage.getScene().setRoot(login.getVista());
    }

    public BorderPane getVista() {
        return vista;
    }
}