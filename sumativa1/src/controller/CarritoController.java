/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package controller;

import model.Pedido;
import model.Producto;
import view.CarritoView;

public class CarritoController {
    private Pedido pedido;
    private CarritoView vista;

    public CarritoController(Pedido pedido, CarritoView vista) {
        this.pedido = pedido;
        this.vista = vista;
    }

    public void agregarProducto(Producto p) { pedido.agregarProducto(p); }
    public void eliminarProducto(Producto p) { pedido.eliminarProducto(p); }
    public void mostrarCarrito() { vista.mostrarCarrito(pedido); }
}
