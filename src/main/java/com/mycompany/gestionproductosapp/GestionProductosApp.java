/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.gestionproductosapp;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 *
 * @author Reyna Ibañez Tome
 */
public class GestionProductosApp {

    private List<Producto> inventario = new ArrayList<>();

    // Inicializar algunos productos de ejemplo
    public void inicializarInventario() {
        inventario.add(new Producto("Bolso chico de dama", "Accesorios", 175, 20, true));
        inventario.add(new Producto("Cartera de dama disney", "Accesorios", 155, 6, true));
        inventario.add(new Producto("Cartera de dama", "Accesorios", 135, 6, true));
        inventario.add(new Producto("Bolso de dama mediana", "Accesorios", 180, 0, false));
        inventario.add(new Producto("Bolso de dama disney", "Accesorios", 250, 2, true));
        inventario.add(new Producto("Bolso de dama grande", "Accesorios", 300, 5, true));                       // 1 mueble
        inventario.add(new Producto("Mochila de disney", "Accesorios", 250, 5, true));                             // 1 electrónica
        inventario.add(new Producto("muñequera coach", "Accesorios", 110, 1, false));             // 1 electrónica
        inventario.add(new Producto("muñequera", "Accesorios", 60, 3, true));                                    // 1 categoría extra
    }

    // Función de orden superior
    public void ejecutarOperacion(String titulo, Runnable operacion) {
        System.out.println("\n " + titulo + " ");
        operacion.run();
    }

    public static void main(String[] args) {

        GestionProductosApp app = new GestionProductosApp();
        app.inicializarInventario();

       
        // 1. Runnable mostrarCatalogo:
        
        Runnable mostrarCatalogo = () -> app.inventario.forEach(System.out::println);

        
        // 2. Runnable calcularEstadisticas:
        
        Runnable calcularEstadisticas = () -> {

            double precioPromedio = app.inventario.stream()
                    .filter(Producto::isDisponible)
                    .mapToDouble(Producto::getPrecio)
                    .average()
                    .orElse(0);

            int totalStock = app.inventario.stream()
                    .mapToInt(Producto::getStock)
                    .sum();

            Producto masCaro = app.inventario.stream()
                    .max(Comparator.comparingDouble(Producto::getPrecio))
                    .orElse(null);

            Producto masBarato = app.inventario.stream()
                    .min(Comparator.comparingDouble(Producto::getPrecio))
                    .orElse(null);

            System.out.println("Precio promedio (solo productos disponibles): " + precioPromedio);
            System.out.println("Total de productos en stock: " + totalStock);
            System.out.println("Producto mas caro: " + masCaro);
            System.out.println("Producto mas barato: " + masBarato);
        };

        
        // 3. Runnable aplicarDescuento:
        
        Runnable aplicarDescuento = () -> {
            String categoriaObjetivo = "Accesorio";
            double descuento = 0.10;

            app.inventario.stream()
                    .filter(p -> p.getCategoria().equalsIgnoreCase(categoriaObjetivo))
                    .forEach(p -> {
                        double nuevoPrecio = p.getPrecio() * (1 - descuento);

                        System.out.println(
                            p.getNombre() + " aplica descuento -> | Precio original: " +
                            p.getPrecio() + " | Nuevo precio: " + nuevoPrecio
                        );
                    });
        };

        // =======================
        // Ejecutar todas las lambdas usando la función superior
        // =======================
        app.ejecutarOperacion("Mostrar Catalogo", mostrarCatalogo);
        app.ejecutarOperacion("Calcular Estadisticas", calcularEstadisticas);
        app.ejecutarOperacion("Aplicar Descuento (10%) a Accesorios", aplicarDescuento);
    }
}


