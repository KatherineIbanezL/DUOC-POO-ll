/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import model.DiscountManager;
import model.Producto;
import view.DescuentoView;

public class DescuentoController {
    private DiscountManager manager = DiscountManager.getInstance();
    private DescuentoView vista;

    public DescuentoController(DescuentoView vista) {
        this.vista = vista;
    }

    public void aplicarDescuento(Producto producto) {
        double precioFinal = manager.aplicarDescuentos(producto);
        vista.mostrarDescuentoAplicado(producto, precioFinal);
    }
}
