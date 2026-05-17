package com.cafeteria.cafeteriafx;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;

public class PantallaPedido {

    private final Stage stage;
    private final PantallaUsuario pantallaUsuario;
    private final Estadisticas estadisticas;
    private final BorderPane vista;

    public PantallaPedido(Stage stage, PantallaUsuario pantallaUsuario,
                          Estadisticas estadisticas) {
        this.stage           = stage;
        this.pantallaUsuario = pantallaUsuario;
        this.estadisticas    = estadisticas;
        this.vista           = new BorderPane();
        construir();
    }

    private void construir() {
        vista.setStyle("-fx-background-color: #0d0602;");
        vista.setTop(construirHeader());
        vista.setCenter(construirContenido());
    }

    private HBox construirHeader() {
        HBox header = new HBox();
        header.getStyleClass().add("header");
        header.setAlignment(Pos.CENTER_LEFT);

        Label titulo = new Label("Cafetería CUUT");
        titulo.getStyleClass().add("header-titulo");

        Region esp = new Region();
        HBox.setHgrow(esp, Priority.ALWAYS);

        Label lblSeccion = new Label("RESUMEN DE PEDIDO");
        lblSeccion.setStyle("-fx-text-fill: #d9c2b2; -fx-font-size: 11px;");

        Button btnVolver = new Button("← Volver al Menú");
        btnVolver.getStyleClass().add("btn-salir");
        btnVolver.setOnAction(e -> volverAlMenu());

        header.getChildren().addAll(titulo, esp, lblSeccion, btnVolver);
        HBox.setMargin(lblSeccion, new Insets(0, 16, 0, 0));
        HBox.setMargin(btnVolver,  new Insets(0, 0,  0, 8));
        return header;
    }

    private ScrollPane construirContenido() {
        VBox contenido = new VBox(16);
        contenido.setPadding(new Insets(32, 60, 32, 60));
        contenido.setStyle("-fx-background-color: #0d0602;");

        List<Producto> carrito = pantallaUsuario.carrito;

        if (carrito.isEmpty()) {
            VBox vacio = new VBox(12);
            vacio.setAlignment(Pos.CENTER);
            vacio.setPadding(new Insets(80));

            Label lblVacio = new Label("( carrito vacío )");
            lblVacio.setStyle(
                    "-fx-text-fill: #534438; -fx-font-size: 18px; -fx-font-style: italic;");

            Label lblSub = new Label(
                    "Agrega productos desde el menú para comenzar.");
            lblSub.setStyle("-fx-text-fill: #a18d7e; -fx-font-size: 13px;");

            Button btnMenu = new Button("← Ir al Menú");
            btnMenu.getStyleClass().add("btn-pedido");
            btnMenu.setOnAction(e -> volverAlMenu());

            vacio.getChildren().addAll(lblVacio, lblSub, btnMenu);
            contenido.getChildren().add(vacio);
        } else {
            // Encabezado tabla
            HBox encabezado = new HBox();
            encabezado.setStyle(
                    "-fx-background-color: #231a11; -fx-padding: 10 16 10 16; " +
                            "-fx-border-color: #534438; -fx-border-width: 0 0 1 0;");

            Label lblProd = new Label("Producto");
            lblProd.setStyle(
                    "-fx-text-fill: #a18d7e; -fx-font-size: 12px; -fx-font-weight: bold;");
            lblProd.setPrefWidth(500);

            Label lblPrecio = new Label("Precio");
            lblPrecio.setStyle(
                    "-fx-text-fill: #a18d7e; -fx-font-size: 12px; -fx-font-weight: bold;");
            lblPrecio.setPrefWidth(100);

            encabezado.getChildren().addAll(lblProd, lblPrecio);

            // Filas de productos
            VBox filas = new VBox();
            for (int i = 0; i < carrito.size(); i++) {
                Producto p = carrito.get(i);
                HBox fila = new HBox();
                fila.getStyleClass().add(
                        i % 2 == 0 ? "pedido-fila-par" : "pedido-fila-impar");
                fila.setAlignment(Pos.CENTER_LEFT);

                Label lblNombre = new Label(p.getNombre());
                lblNombre.getStyleClass().add("pedido-nombre");
                lblNombre.setPrefWidth(500);

                Label lblP = new Label(p.getPrecioFormateado());
                lblP.getStyleClass().add("pedido-precio");
                lblP.setPrefWidth(100);

                final int idx = i;
                Button btnEliminar = new Button("✕");
                btnEliminar.setStyle(
                        "-fx-background-color: #93000a; -fx-text-fill: #ffb4ab; " +
                                "-fx-font-size: 11px; -fx-cursor: hand; " +
                                "-fx-background-radius: 4px; -fx-border-color: transparent;");
                btnEliminar.setOnAction(e -> eliminarProducto(idx));

                fila.getChildren().addAll(lblNombre, lblP, btnEliminar);
                filas.getChildren().add(fila);
            }

            // Total
            double total = carrito.stream()
                    .mapToDouble(Producto::getPrecio).sum();

            HBox filaTotal = new HBox();
            filaTotal.setAlignment(Pos.CENTER_RIGHT);
            filaTotal.setPadding(new Insets(16, 0, 0, 0));

            Label lblTotal = new Label(
                    String.format("TOTAL A PAGAR:  $%.2f", total));
            lblTotal.getStyleClass().add("pedido-total");
            filaTotal.getChildren().add(lblTotal);

            // Botones
            HBox filaBtns = new HBox(16);
            filaBtns.setAlignment(Pos.CENTER_RIGHT);
            filaBtns.setPadding(new Insets(16, 0, 0, 0));

            Button btnVaciar = new Button("Vaciar carrito");
            btnVaciar.getStyleClass().add("btn-vaciar");
            btnVaciar.setPrefWidth(180);
            btnVaciar.setOnAction(e -> vaciarCarrito());

            Button btnPagar = new Button("Confirmar y Pagar");
            btnPagar.getStyleClass().add("btn-pagar");
            btnPagar.setPrefWidth(220);
            btnPagar.setOnAction(e -> gestionarPago());

            filaBtns.getChildren().addAll(btnVaciar, btnPagar);
            contenido.getChildren().addAll(
                    encabezado, filas, filaTotal, filaBtns);
        }

        ScrollPane scroll = new ScrollPane(contenido);
        scroll.getStyleClass().add("scroll-pane");
        scroll.setFitToWidth(true);
        scroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scroll.setStyle("-fx-background-color: #0d0602;");
        return scroll;
    }

    private void eliminarProducto(int idx) {
        if (idx < pantallaUsuario.carrito.size()) {
            pantallaUsuario.carrito.remove(idx);
            pantallaUsuario.actualizarContadorMenu();
            stage.getScene().setRoot(
                    new PantallaPedido(
                            stage, pantallaUsuario, estadisticas).getVista());
        }
    }

    private void vaciarCarrito() {
        pantallaUsuario.carrito.clear();
        pantallaUsuario.actualizarContadorMenu();
        stage.getScene().setRoot(
                new PantallaPedido(
                        stage, pantallaUsuario, estadisticas).getVista());
    }

    private void gestionarPago() {
        if (pantallaUsuario.carrito.isEmpty()) {
            mostrarAlerta("Atención", "El carrito está vacío");
            return;
        }

        // Confirmación de pago
        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar Pago");
        confirmacion.setHeaderText(null);
        confirmacion.setContentText("¿Deseas confirmar el pago?");
        Optional<ButtonType> resultado = confirmacion.showAndWait();

        if (resultado.isPresent() && resultado.get() == ButtonType.OK) {

            // Pregunta si desea ticket
            Alert ticketAlert = new Alert(Alert.AlertType.CONFIRMATION);
            ticketAlert.setTitle("Ticket");
            ticketAlert.setHeaderText(null);
            ticketAlert.setContentText(
                    "¿Deseas generar el ticket de compra en PDF?");
            Optional<ButtonType> resTicket = ticketAlert.showAndWait();

            if (resTicket.isPresent() && resTicket.get() == ButtonType.OK) {
                try {
                    String archivo = GeneradorTicket.generarTicket(
                            pantallaUsuario.carrito);
                    mostrarAlerta("Ticket Generado",
                            "Ticket guardado como:\n" + archivo);
                } catch (Exception e) {
                    mostrarAlerta("Error",
                            "No se pudo generar el PDF:\n" + e.getMessage());
                }
            }

            // Registra la venta en AppContext para que el admin la vea
            String hora = LocalTime.now().format(
                    DateTimeFormatter.ofPattern("HH:mm"));
            AppContext.getEstadisticas().registrarVenta(
                    pantallaUsuario.carrito, hora);

            mostrarAlerta("Pago Exitoso",
                    "El pago se realizó correctamente.");

            pantallaUsuario.carrito.clear();
            pantallaUsuario.actualizarContadorMenu();
            volverAlMenu();
        }
    }

    private void mostrarAlerta(String titulo, String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }

    private void volverAlMenu() {
        stage.getScene().setRoot(pantallaUsuario.getVista());
    }

    public BorderPane getVista() {
        return vista;
    }
}