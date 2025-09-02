/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package patterns.decorator;

import model.Producto;

public abstract class DescuentoDecorator implements Component {
    protected Component componente;

    public DescuentoDecorator(Component componente) {
        this.componente = componente;
    }

    // Constructor vacío para agregar luego desde DiscountManager
    public DescuentoDecorator() { }

    public void setComponente(Component componente) {
        this.componente = componente;
    }

    public abstract double getPrecioConDescuento(Producto producto);
}
