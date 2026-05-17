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

public class TarjetaCombo extends VBox {

    private final String[] datos;
    private final PantallaUsuario pantallaUsuario;

    public TarjetaCombo(String[] datos, PantallaUsuario pantallaUsuario) {
        this.datos           = datos;
        this.pantallaUsuario = pantallaUsuario;
        setStyle("-fx-background-color: #231a11; -fx-border-color: #ffb77b; " +
                "-fx-border-width: 1px; -fx-border-radius: 12px; " +
                "-fx-background-radius: 12px;");
        setPrefWidth(680);
        setMaxWidth(680);
        setSpacing(10);
        setPadding(new Insets(20));
        setAlignment(Pos.CENTER);
        construir();
    }

    private void construir() {
        // Título
        Label lblTitulo = new Label(datos[0]);
        lblTitulo.setStyle("-fx-text-fill: #ffb77b; -fx-font-size: 16px; -fx-font-weight: bold;");

        // Fila de imágenes
        HBox filaImgs = new HBox(12);
        filaImgs.setAlignment(Pos.CENTER);

        for (int i = 2; i <= 4; i++) {
            StackPane bloque = new StackPane();
            bloque.setStyle("-fx-background-color: #281e15; -fx-background-radius: 8px;");
            bloque.setPrefSize(160, 130);
            bloque.setMinSize(160, 130);
            bloque.setMaxSize(160, 130);

            // Busca la imagen del producto en el catálogo
            String rutaImg = buscarRutaImagen(datos[i]);
            boolean imgCargada = false;

            if (rutaImg != null) {
                try {
                    java.io.InputStream stream = getClass().getResourceAsStream(rutaImg);
                    if (stream != null) {
                        Image img = new Image(stream, 155, 125, true, true);
                        ImageView iv = new ImageView(img);
                        iv.setFitWidth(155);
                        iv.setFitHeight(125);
                        iv.setPreserveRatio(true);
                        bloque.getChildren().add(iv);
                        imgCargada = true;
                    }
                } catch (Exception ex) {
                    imgCargada = false;
                }
            }

            if (!imgCargada) {
                Label lbl = new Label(datos[i]);
                lbl.setStyle("-fx-text-fill: #a18d7e; -fx-font-size: 10px;");
                lbl.setWrapText(true);
                lbl.setMaxWidth(140);
                bloque.getChildren().add(lbl);
            }

            filaImgs.getChildren().add(bloque);
        }

        // Nombres de productos
        Label lblNombres = new Label(datos[2] + "  +  " + datos[3] + "  +  " + datos[4]);
        lblNombres.setStyle("-fx-text-fill: #d9c2b2; -fx-font-size: 12px;");

        // Precio
        Label lblPrecio = new Label("$" + datos[1]);
        lblPrecio.setStyle("-fx-text-fill: #8dd888; -fx-font-size: 18px; -fx-font-weight: bold;");

        // Botón añadir
        Button btnAnadir = new Button("Añadir Combo");
        btnAnadir.getStyleClass().add("btn-anadir");
        btnAnadir.setPrefWidth(200);
        btnAnadir.setOnAction(e -> anadirCombo());

        getChildren().addAll(lblTitulo, filaImgs, lblNombres, lblPrecio, btnAnadir);
    }

    private String buscarRutaImagen(String nombreProducto) {
        // Busca el producto en todas las categorías del catálogo
        for (Producto p : Catalogo.getCafes()) {
            if (p.getNombre().equals(nombreProducto)) return p.getRutaImagen();
        }
        for (Producto p : Catalogo.getTes()) {
            if (p.getNombre().equals(nombreProducto)) return p.getRutaImagen();
        }
        for (Producto p : Catalogo.getPostres()) {
            if (p.getNombre().equals(nombreProducto)) return p.getRutaImagen();
        }
        for (Producto p : Catalogo.getDesayunos()) {
            if (p.getNombre().equals(nombreProducto)) return p.getRutaImagen();
        }
        return null;
    }

    private void anadirCombo() {
        double precio = Double.parseDouble(datos[1]);
        pantallaUsuario.carrito.add(new Producto("COMBO: " + datos[2], precio,  "Cafe", ""));
        pantallaUsuario.carrito.add(new Producto("  + "   + datos[3],  0.0,     "Cafe", ""));
        pantallaUsuario.carrito.add(new Producto("  + "   + datos[4],  0.0,     "Cafe", ""));
        pantallaUsuario.actualizarContadorMenu();

        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setTitle("Combo");
        alerta.setHeaderText(null);
        alerta.setContentText("Combo " + datos[0] + " añadido al pedido");
        alerta.showAndWait();
    }
}