package com.cafeteria.cafeteriafx;

import java.io.*;

public class AppContext {

    private static final String ARCHIVO = "estadisticas.dat";
    private static Estadisticas estadisticas = cargarEstadisticas();

    public static Estadisticas getEstadisticas() {
        return estadisticas;
    }

    // Guarda las estadisticas en un archivo binario
    public static void guardarEstadisticas() {
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(ARCHIVO))) {
            oos.writeObject(estadisticas);
            System.out.println("Estadisticas guardadas correctamente.");
        } catch (IOException e) {
            System.err.println("Error al guardar estadisticas: " + e.getMessage());
        }
    }

    // Carga las estadisticas desde el archivo binario
    // Si no existe el archivo crea unas estadisticas nuevas
    private static Estadisticas cargarEstadisticas() {
        File archivo = new File(ARCHIVO);
        if (!archivo.exists()) {
            System.out.println("No hay datos previos, iniciando desde cero.");
            return new Estadisticas();
        }
        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream(ARCHIVO))) {
            Estadisticas cargadas = (Estadisticas) ois.readObject();
            System.out.println("Estadisticas cargadas correctamente.");
            return cargadas;
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error al cargar estadisticas: " + e.getMessage());
            return new Estadisticas();
        }
    }
}