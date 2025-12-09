package scr.com;

import scr.com.clases.TiendaElectronica;
import scr.com.clases.Televisor;
import scr.com.clases.ComputadoraPortatil;

public class Aplicacion {
    public static void main(String[] args) {
        // Crear una instancia de la tienda
        TiendaElectronica tienda = new TiendaElectronica();
        
        System.out.println("╔════════════════════════════════════════════╗");
        System.out.println("║  SISTEMA DE INVENTARIO - TIENDA ELECTRÓNICA║");
        System.out.println("╚════════════════════════════════════════════╝\n");
        
        // Crear y agregar televisores al inventario
        System.out.println("--- AGREGANDO PRODUCTOS AL INVENTARIO ---\n");
        
        Televisor tv1 = new Televisor("Samsung Smart TV", 599.99, 10, "55 pulgadas", "4K UHD");
        tienda.agregarProducto(tv1);
        
        Televisor tv2 = new Televisor("LG OLED TV", 1299.99, 5, "65 pulgadas", "4K OLED");
        tienda.agregarProducto(tv2);
        
        Televisor tv3 = new Televisor("Sony Bravia", 799.99, 3, "50 pulgadas", "Full HD");
        tienda.agregarProducto(tv3);
        
        // Crear y agregar computadoras portátiles al inventario
        ComputadoraPortatil laptop1 = new ComputadoraPortatil(
            "MacBook Pro", 2499.99, 8, "Apple", "16GB", "MBP-2024-001"
        );
        tienda.agregarProducto(laptop1);
        
        ComputadoraPortatil laptop2 = new ComputadoraPortatil(
            "Dell XPS 15", 1799.99, 12, "Dell", "32GB", "DXPS-2024-045"
        );
        tienda.agregarProducto(laptop2);
        
        ComputadoraPortatil laptop3 = new ComputadoraPortatil(
            "HP Pavilion", 899.99, 15, "HP", "8GB", "HPP-2024-123"
        );
        tienda.agregarProducto(laptop3);
        
        // Mostrar todos los productos disponibles
        tienda.mostrarTodosLosProductos();
        
        // Realizar algunas ventas
        System.out.println("\n--- REALIZANDO VENTAS ---\n");
        
        tienda.realizarVenta("Samsung Smart TV", 3);
        tienda.realizarVenta("MacBook Pro", 2);
        tienda.realizarVenta("Dell XPS 15", 5);
        tienda.realizarVenta("Sony Bravia", 3);
        
        // Intentar vender un producto agotado
        System.out.println();
        tienda.realizarVenta("Sony Bravia", 1);
        
        // Intentar vender un producto que no existe
        System.out.println();
        tienda.realizarVenta("iPhone 15", 1);
        
        // Mostrar el inventario actualizado después de las ventas
        System.out.println("\n--- INVENTARIO ACTUALIZADO DESPUÉS DE VENTAS ---");
        tienda.mostrarTodosLosProductos();
        
        // Buscar un producto específico
        System.out.println("\n--- BÚSQUEDA DE PRODUCTO ESPECÍFICO ---\n");
        System.out.println("Buscando 'LG OLED TV'...");
        var productoEncontrado = tienda.buscarProductoPorNombre("LG OLED TV");
        if (productoEncontrado != null) {
            System.out.println("¡Producto encontrado!\n");
            productoEncontrado.mostrarInformacion();
        } else {
            System.out.println("Producto no encontrado.");
        }
    }
}
