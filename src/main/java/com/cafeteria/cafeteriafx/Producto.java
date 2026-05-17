package com.cafeteria.cafeteriafx;

import java.io.Serializable;

public class Producto implements Serializable {

    private static final long serialVersionUID = 1L;

    private String nombre;
    private double precio;
    private String categoria;
    private String rutaImagen;

    public Producto(String nombre, double precio, String categoria, String rutaImagen) {
        this.nombre     = nombre;
        this.precio     = precio;
        this.categoria  = categoria;
        this.rutaImagen = rutaImagen;
    }

    public String getNombre()     { return nombre; }
    public double getPrecio()     { return precio; }
    public String getCategoria()  { return categoria; }
    public String getRutaImagen() { return rutaImagen; }

    public String getPrecioFormateado() {
        return String.format("$%.0f", precio);
    }
}