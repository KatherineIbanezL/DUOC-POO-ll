/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

import model.Producto;

public class DescuentoView {
    public void mostrarDescuentoAplicado(Producto p, double precioFinal) {
        System.out.println("\nEl precio con descuento aplicado a " + p.getNombre() + " es de: $" + precioFinal);
    }
}
