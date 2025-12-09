package scr.com.clases;

public class ComputadoraPortatil extends ProductoElectrodomestico {
    private String marca;
    private String memoriaRAM;
    private String numeroSerie;
    
    public ComputadoraPortatil(String nombre, double precio, int cantidadDisponible,
                            String marca, String memoriaRAM, String numeroSerie) {
        super(nombre, precio, cantidadDisponible);
        this.marca = marca;
        this.memoriaRAM = memoriaRAM;
        this.numeroSerie = numeroSerie;
    }
    
    public String getMarca() {
        return marca;
    }
    
    public String getMemoriaRAM() {
        return memoriaRAM;
    }
    
    public String getNumeroSerie() {
        return numeroSerie;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }
    
    public void setMemoriaRAM(String memoriaRAM) {
        this.memoriaRAM = memoriaRAM;
    }
    
    public void setNumeroSerie(String numeroSerie) {
        this.numeroSerie = numeroSerie;
    }
    
    @Override
    public void mostrarInformacion() {
        System.out.println("=== Información de la Computadora Portátil ===");
        System.out.println("Nombre: " + getNombre());
        System.out.println("Precio: $" + getPrecio());
        System.out.println("Cantidad disponible: " + getCantidadDisponible());
        System.out.println("Marca: " + marca);
        System.out.println("Memoria RAM: " + memoriaRAM);
        System.out.println("Número de serie: " + numeroSerie);
    }
}