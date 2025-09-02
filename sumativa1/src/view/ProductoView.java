/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

import model.Producto;
import java.util.List;

public class ProductoView {
    public void mostrarProductos(List<Producto> productos) {
        System.out.println("Lista de productos disponibles:");
        int i = 1;
        for (Producto p : productos) {
            System.out.println(i + ". " + p.getNombre() +
                               " (" + p.getCategoria() + ") - $" + p.getPrecio());
            i++;
        }
    }
}
