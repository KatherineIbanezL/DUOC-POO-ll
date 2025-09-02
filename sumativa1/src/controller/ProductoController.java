/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import model.Producto;
import view.ProductoView;
import java.util.List;

public class ProductoController {
    private List<Producto> productos;
    private ProductoView vista;

    public ProductoController(List<Producto> productos, ProductoView vista) {
        this.productos = productos;
        this.vista = vista;
    }

    public void mostrarProductos() {
        vista.mostrarProductos(productos);
    }
}
