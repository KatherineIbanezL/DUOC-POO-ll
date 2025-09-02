/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package patterns.decorator;

import model.Producto;

public class Descuento10 extends DescuentoDecorator {

    public Descuento10() {
        super();
    }

    @Override
    public double getPrecioConDescuento(Producto producto) {
        double precio = componente.getPrecioConDescuento(producto);
        return precio * 0.9;
    }
}
