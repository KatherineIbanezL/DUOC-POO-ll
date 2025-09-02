/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package patterns.command;

import controller.CarritoController;
import model.Producto;

public class EliminarProdCommand implements Command {
    private CarritoController carrito;
    private Producto producto;

    public EliminarProdCommand(CarritoController carrito, Producto producto) {
        this.carrito = carrito;
        this.producto = producto;
    }

    @Override
    public void ejecutar() {
        carrito.eliminarProducto(producto);
        System.out.println("Producto eliminado: " + producto.getNombre());
    }
}
