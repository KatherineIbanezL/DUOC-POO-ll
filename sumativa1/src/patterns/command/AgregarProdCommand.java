/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package patterns.command;

import controller.CarritoController;
import model.Producto;

public class AgregarProdCommand implements Command {
    private CarritoController carrito;
    private Producto producto;

    public AgregarProdCommand(CarritoController carrito, Producto producto) {
        this.carrito = carrito;
        this.producto = producto;
    }

    @Override
    public void ejecutar() {
        carrito.agregarProducto(producto);
        System.out.println("Producto agregado: " + producto.getNombre());
    }
}
