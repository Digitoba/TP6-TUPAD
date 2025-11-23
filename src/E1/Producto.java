
package E1;

import java.util.ArrayList;

public class Producto {
    
    private String id;
    private String nombre;
    private double precio;
    private int cantidad;
    private CategoriaProducto categoria;

    public Producto(String id, String nombre, double precio, int cantidad, CategoriaProducto categoria) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
        this.categoria = categoria;
    }

    
    public void mostrarInfo(String id) {
        System.out.println("Producto: " + "id: " + id + ", nombre: " + nombre + ", precio: " + precio + ", cantidad: " + cantidad + ", categoria: " + categoria);
    }

    public String getId() {
        return id;
    }

    public CategoriaProducto getCategoria() {
        return categoria;
    }

    public void setCantidad(int cantidad) {
        if (cantidad < 0) {
            System.out.println("No puede ser negativo.");
        } else {
         this.cantidad = cantidad;   
        }
    }

    public int getStock() {
        return cantidad;
    }

    public double getPrecio() {
        return precio;
    }

    @Override
    public String toString() {
        return "Producto{" + "id=" + id + ", nombre=" + nombre + ", precio=" + precio + ", cantidad=" + cantidad + ", categoria=" + categoria + '}';
    }
    

}
