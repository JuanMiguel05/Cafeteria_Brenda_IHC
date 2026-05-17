package com.cafeteria.cafeteriafx;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class TarjetaProducto extends VBox {

    private final Producto producto;
    private final PantallaUsuario pantallaUsuario;
    private int cantidad = 1;
    private Label lblCantidad;

    public TarjetaProducto(Producto producto, PantallaUsuario pantallaUsuario) {
        this.producto        = producto;
        this.pantallaUsuario = pantallaUsuario;
        getStyleClass().add("tarjeta");
        setAlignment(Pos.TOP_CENTER);
        setSpacing(8);
        construir();
    }

    private void construir() {
        // Zona imagen
        StackPane zonaImg = new StackPane();
        zonaImg.getStyleClass().add("tarjeta-zona-img");
        zonaImg.setPrefHeight(160);
        zonaImg.setMinHeight(160);
        zonaImg.setMaxHeight(160);

        try {
            String ruta = producto.getRutaImagen();
            java.io.InputStream stream = getClass().getResourceAsStream(ruta);
            if (stream != null) {
                Image img = new Image(stream, 220, 155, true, true);
                ImageView iv = new ImageView(img);
                iv.setFitWidth(220);
                iv.setFitHeight(155);
                iv.setPreserveRatio(true);
                zonaImg.getChildren().add(iv);
            } else {
                Label placeholder = new Label("[foto]");
                placeholder.setStyle("-fx-text-fill: #a18d7e; -fx-font-style: italic;");
                zonaImg.getChildren().add(placeholder);
            }
        } catch (Exception e) {
            Label placeholder = new Label("[foto]");
            placeholder.setStyle("-fx-text-fill: #a18d7e; -fx-font-style: italic;");
            zonaImg.getChildren().add(placeholder);
        }

        // Nombre
        Label lblNombre = new Label(producto.getNombre());
        lblNombre.getStyleClass().add("tarjeta-nombre");
        lblNombre.setWrapText(true);
        lblNombre.setMaxWidth(210);
        lblNombre.setAlignment(Pos.CENTER);
        VBox.setMargin(lblNombre, new Insets(8, 10, 0, 10));

        // Precio
        Label lblPrecio = new Label(producto.getPrecioFormateado());
        lblPrecio.getStyleClass().add("tarjeta-precio");

        // Fila cantidad
        HBox filaCant = new HBox(10);
        filaCant.setAlignment(Pos.CENTER);

        Button btnMenos = new Button("-");
        btnMenos.getStyleClass().add("btn-cantidad");
        btnMenos.setOnAction(e -> disminuir());

        lblCantidad = new Label("1");
        lblCantidad.getStyleClass().add("lbl-cantidad");

        Button btnMas = new Button("+");
        btnMas.getStyleClass().add("btn-cantidad");
        btnMas.setOnAction(e -> aumentar());

        filaCant.getChildren().addAll(btnMenos, lblCantidad, btnMas);

        // Botón añadir
        Button btnAnadir = new Button("Añadir al pedido");
        btnAnadir.getStyleClass().add("btn-anadir");
        btnAnadir.setOnAction(e -> agregarAlCarrito());
        VBox.setMargin(btnAnadir, new Insets(0, 10, 12, 10));

        getChildren().addAll(zonaImg, lblNombre, lblPrecio, filaCant, btnAnadir);
    }

    private void aumentar() {
        if (cantidad < 10) {
            cantidad++;
            lblCantidad.setText(String.valueOf(cantidad));
        }
    }

    private void disminuir() {
        if (cantidad > 1) {
            cantidad--;
            lblCantidad.setText(String.valueOf(cantidad));
        }
    }

    private void agregarAlCarrito() {
        for (int i = 0; i < cantidad; i++) {
            pantallaUsuario.carrito.add(producto);
        }
        pantallaUsuario.actualizarContadorMenu();

        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setTitle("Añadido");
        alerta.setHeaderText(null);
        alerta.setContentText(cantidad + "x " + producto.getNombre() + " agregado al pedido");
        alerta.showAndWait();

        cantidad = 1;
        lblCantidad.setText("1");
    }
}