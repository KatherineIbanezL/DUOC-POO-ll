/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package patterns.decorator;

import model.Producto;

public class DescuentoCategoria extends DescuentoDecorator {
    private String categoria;
    private double porcentaje = 0.8;

    public DescuentoCategoria(String categoria) {
        super();
        this.categoria = categoria;
    }

    @Override
    public double getPrecioConDescuento(Producto producto) {
        double precio = componente.getPrecioConDescuento(producto);
        if (producto.getCategoria().equalsIgnoreCase(categoria)) {
            return precio * porcentaje;
        }
        return precio;
    }
}
