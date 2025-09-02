import model.*;
import view.*;
import controller.*;
import patterns.command.*;
import patterns.decorator.*;
import model.ProductoRepository;

import java.util.*;

public class Main {
    public static void main(String[] args) {

        //productos
        List<Producto> productos = ProductoRepository.obtenerProductos();

        // Vistas
        ProductoView productoView = new ProductoView();
        CarritoView carritoView = new CarritoView();
        DescuentoView descuentoView = new DescuentoView();

        
        // Pedido y controladores
        Pedido pedido = new Pedido();
        ProductoController productoController = new ProductoController(productos, productoView);
        CarritoController carritoController = new CarritoController(pedido, carritoView);
        DescuentoController descuentoController = new DescuentoController(descuentoView);


        // Configurar DiscountManager
        DiscountManager manager = DiscountManager.getInstance();
        manager.agregarDescuento(new Descuento10()); //Descuento del 10%           
        manager.agregarDescuento(new DescuentoCategoria("Zapatos")); //Descuento para calzado


        Scanner sc = new Scanner(System.in);
        boolean continuar = true;

        while (continuar) {
            System.out.println("\n--- MENÚ ---");
            System.out.println("1. Ver productos");
            System.out.println("2. Agregar producto al carrito");
            System.out.println("3. Ver carrito");
            System.out.println("4. Aplicar descuentos");
            System.out.println("5. Eliminar producto del carrito");
            System.out.println("6. Finalizar compra");
            System.out.println("7. Salir");
            System.out.print("Elige una opción: ");
            int opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    productoController.mostrarProductos();
                    break;

                case 2:
                    productoController.mostrarProductos();
                    System.out.print("Ingresa el número del producto que deseas agregar: ");
                    int indiceAgregar = sc.nextInt();
                    sc.nextLine();

                    if (indiceAgregar >= 1 && indiceAgregar <= productos.size()) {
                        Producto elegido = productos.get(indiceAgregar - 1);

                        // Verificar si ya se vendió
                        if (elegido.isVendido()) {
                            System.out.println("Este producto ya se vendió y no puede volver a agregarse.");
                        }
                        else if (pedido.getProductos().stream().anyMatch(p -> p.getId() == elegido.getId())) {
                            System.out.println("Este producto ya está en el carrito.");
                        } 
                        else {
                            Command agregar = new AgregarProdCommand(carritoController, elegido);
                            agregar.ejecutar();
                        }

                    } else {
                        System.out.println("Opción inválida.");
                    }
                    break;


                case 3:
                    carritoController.mostrarCarrito();
                    break;

                case 4:
                    for (Producto p : pedido.getProductos()) {
                        descuentoController.aplicarDescuento(p);
                    }
                    break;

                case 5:
                    // Mostrar carrito con índices
                    carritoController.mostrarCarrito();

                    List<Producto> productosCarrito = pedido.getProductos();
                    if (productosCarrito.isEmpty()) {
                        break; 
                    }

                    System.out.print("Ingresa el número del producto que deseas eliminar: ");
                    int indice = sc.nextInt();
                    sc.nextLine();

                    if (indice >= 1 && indice <= productosCarrito.size()) {
                        Producto eliminar = productosCarrito.get(indice - 1);
                        Command cmdEliminar = new EliminarProdCommand(carritoController, eliminar);
                        cmdEliminar.ejecutar();
                    } else {
                        System.out.println("Opción inválida.");
                    }
                    break;


                case 6:
                    if (pedido.getProductos().isEmpty()) {
                        System.out.println("El carrito está vacío, no hay nada para comprar.");
                        break;
                    }

                    double total = 0;
                    System.out.println("\nCompra finalizada. Resumen:");
                    for (Producto p : pedido.getProductos()) {
                        double precioFinal = manager.aplicarDescuentos(p);
                        double descuento = p.getPrecio() - precioFinal;
                        System.out.println("- " + p.getNombre() + " | Precio original: $" + p.getPrecio() +
                                           " | Descuento: " + String.format("%.0f", (descuento / p.getPrecio() * 100)) + "% | Precio final: $" + precioFinal);
                        total += precioFinal;
                    }

                    System.out.println("Total a pagar: $" + total);

                    // Vaciar carrito después de la compra
                    pedido.getProductos().clear();
                    System.out.println("Gracias por su compra!\n");
                    break;
                    
                case 7:
                    continuar = false;
                    System.out.println("Gracias por comprar!");
                    break;
                
                default:
                    System.out.println("Opción inválida.");
            }
        }
        sc.close();
    }
}
