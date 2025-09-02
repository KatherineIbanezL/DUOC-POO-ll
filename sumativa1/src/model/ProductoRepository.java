/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.Arrays;
import java.util.List;

public class ProductoRepository {

    public static List<Producto> obtenerProductos() {
        return Arrays.asList(
            // Poleras (3)
            new Producto(1, "Polera Roja", "Poleras", 10000),
            new Producto(2, "Polera Animal Print", "Poleras", 12000),
            new Producto(3, "Polera Negra Estampada", "Poleras", 15000),

            // Pantalones (2)
            new Producto(4, "Pantalón Jeans", "Pantalones", 20000),
            new Producto(5, "Pantalón Negro", "Pantalones", 22000),

            // Zapatos (4)
            new Producto(6, "Zapatillas Trekking", "Zapatos", 30000),
            new Producto(7, "Zapatos Formales", "Zapatos", 35000),
            new Producto(8, "Zapatos Casuales", "Zapatos", 28000),
            new Producto(9, "Zapatillas Running", "Zapatos", 30000)
        );
    }
}
