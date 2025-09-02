/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

import model.Pedido;
import model.Producto;
import java.util.List;

public class CarritoView {
    public void mostrarCarrito(Pedido pedido) {
        List<Producto> productos = pedido.getProductos();
        if (productos.isEmpty()) {
            System.out.println("El carrito está vacío.");
            return;
        }

        System.out.println("Carrito actual:");
        int i = 1;
        for (Producto p : productos) {
            System.out.println(i + ". " + p.getNombre() +
                               " (" + p.getCategoria() + ") - $" + p.getPrecio());
            i++;
        }
    }
}

