package com.cafeteria.cafeteriafx;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Estadisticas implements Serializable {

    private static final long serialVersionUID = 1L;

    private double ventasHoy = 0.0;
    private int pedidos = 0;
    private Map<String, Integer> conteoPorProducto = new HashMap<>();
    private List<String[]> historial = new ArrayList<>();
    private Map<String, Double> ventasPorCategoria = new HashMap<>();

    public Estadisticas() {
        ventasPorCategoria.put("Cafe",      0.0);
        ventasPorCategoria.put("Tes",       0.0);
        ventasPorCategoria.put("Postres",   0.0);
        ventasPorCategoria.put("Desayunos", 0.0);
    }

    public void registrarVenta(List<Producto> items, String horaActual) {
        double total = 0.0;
        for (Producto p : items) {
            total += p.getPrecio();

            String nombre = p.getNombre();
            int conteoActual = conteoPorProducto.getOrDefault(nombre, 0);
            conteoPorProducto.put(nombre, conteoActual + 1);

            String cat = p.getCategoria();
            double montoActual = ventasPorCategoria.getOrDefault(cat, 0.0);
            ventasPorCategoria.put(cat, montoActual + p.getPrecio());
        }
        ventasHoy += total;
        pedidos++;
        historial.add(new String[]{horaActual, String.format("$%.2f", total)});
    }

    public double getVentasHoy()    { return ventasHoy; }
    public int getPedidos()          { return pedidos; }

    public double getTicketPromedio() {
        return pedidos == 0 ? 0.0 : ventasHoy / pedidos;
    }

    public Map<String, Integer> getConteoPorProducto() {
        return conteoPorProducto;
    }

    public List<String[]> getHistorial() {
        return historial;
    }

    public Map<String, Double> getVentasPorCategoria() {
        return ventasPorCategoria;
    }

    public String getTopProductoNombre() {
        if (conteoPorProducto.isEmpty()) return "Sin ventas aun";
        String top = "";
        int max = 0;
        for (Map.Entry<String, Integer> e : conteoPorProducto.entrySet()) {
            if (e.getValue() > max) {
                max = e.getValue();
                top = e.getKey();
            }
        }
        return top;
    }

    public int getTopProductoCantidad() {
        if (conteoPorProducto.isEmpty()) return 0;
        int max = 0;
        for (int v : conteoPorProducto.values()) {
            if (v > max) max = v;
        }
        return max;
    }
}