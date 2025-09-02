/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package patterns.decorator;

import model.Producto;

public class BasePrecio implements Component {
    @Override
    public double getPrecioConDescuento(Producto producto) {
        return producto.getPrecio();
    }
}
