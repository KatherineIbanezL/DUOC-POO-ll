/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import patterns.decorator.Component;
import patterns.decorator.BasePrecio;
import patterns.decorator.DescuentoDecorator;

import java.util.ArrayList;
import java.util.List;

public class DiscountManager {
    private static DiscountManager instance;
    private List<DescuentoDecorator> descuentos; 

    private DiscountManager() {
        descuentos = new ArrayList<>();
    }

    public static DiscountManager getInstance() {
        if (instance == null) {
            instance = new DiscountManager();
        }
        return instance;
    }

    // Agregar un decorador
    public void agregarDescuento(DescuentoDecorator descuento) {
        descuentos.add(descuento);
    }

    // Aplicar todos los descuentos a un producto
    public double aplicarDescuentos(Producto producto) {
        Component componente = new BasePrecio();
        for (DescuentoDecorator d : descuentos) {
            d.setComponente(componente); 
            componente = d;
        }
        return componente.getPrecioConDescuento(producto);
    }
}
