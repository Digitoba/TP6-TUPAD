
package E1;


public class Main {


    public static void main(String[] args) {
        
        Inventario inv1 = new Inventario();
        
        inv1.agregarProducto(new Producto("A123", "Pantalon gris", 50.5, 5, CategoriaProducto.ROPA));
        inv1.agregarProducto(new Producto("B851", "Remera Verde", 90, 12, CategoriaProducto.ROPA));
        inv1.agregarProducto(new Producto("D913", "Teclado Tecladin", 75, 9, CategoriaProducto.ELECTRONICA));
        inv1.agregarProducto(new Producto("F257", "Jamon Cocido", 120, 9, CategoriaProducto.ALIMENTOS));
        inv1.agregarProducto(new Producto("H468", "Horno Hornax", 150, 2, CategoriaProducto.HOGAR));
        
        Producto prod1 = inv1.buscarProductoPorID("A123");
        
        prod1.mostrarInfo("A123");
                
        System.out.println("******************");
        
        inv1.listarProductos();
        
        System.out.println("******************");
        
        inv1.buscarProductoPorID("H468");
        
        System.out.println("******************");
        
        inv1.filtrarPorCategoria(CategoriaProducto.ROPA);
        
        System.out.println("******************");
        
        inv1.filtrarPorCategoria(CategoriaProducto.ELECTRONICA);

        System.out.println("******************");

        inv1.eliminarProducto("B851");
        
        System.out.println("******************");
        
        inv1.actualizarStock("D913", 35);
        
        System.out.println("******************");
        
        inv1.listarProductos();
        
        System.out.println("******************");
        
        inv1.obtenerTotalStock();
        
        System.out.println("******************");

        inv1.obtenerProductoConMayorStock();
        
        System.out.println("******************");
        
        inv1.filtrarProductosPorPrecio(120, 175);
        
        System.out.println("******************");
        
        inv1.mostrarCategoriasDisponibles();
        
        System.out.println("******************");
        
        inv1.eliminarProducto("F257");
        
        System.out.println("******************");
        
        inv1.mostrarCategoriasDisponibles();
        
    }
    
}
