package scr.com.clases;

public class Televisor extends ProductoElectrodomestico {
    private String tamañoPantalla;
    private String resolucion;
    
    public Televisor(String nombre, double precio, int cantidadDisponible, 
                    String tamañoPantalla, String resolucion) {
        super(nombre, precio, cantidadDisponible);
        this.tamañoPantalla = tamañoPantalla;
        this.resolucion = resolucion;
    }
    

    public String getTamañoPantalla() {
        return tamañoPantalla;
    }
    
    public String getResolucion() {
        return resolucion;
    }
    
    public void setTamañoPantalla(String tamañoPantalla) {
        this.tamañoPantalla = tamañoPantalla;
    }
    
    public void setResolucion(String resolucion) {
        this.resolucion = resolucion;
    }
    
    @Override
    public void mostrarInformacion() {
        System.out.println("=== Información del Televisor ===");
        System.out.println("Nombre: " + getNombre());
        System.out.println("Precio: $" + getPrecio());
        System.out.println("Cantidad disponible: " + getCantidadDisponible());
        System.out.println("Tamaño de pantalla: " + tamañoPantalla);
        System.out.println("Resolución: " + resolucion);
    }
}