
package E1;

import java.util.ArrayList;

public class Inventario {
        
        private ArrayList<Producto> productos;

        public Inventario() {
            this.productos = new ArrayList<>();
        }

        public void agregarProducto(Producto p) {
            this.productos.add(p);
        }
       
        public void listarProductos() {
            System.out.println("LISTADO DE PRODUCTOS:");
            for (Producto producto : productos) {
                System.out.println(producto);
            }
        }
        
        public Producto buscarProductoPorID(String id) {
            Producto prodPorID = null;
            int i = 0;
            while (i < productos.size() && !this.productos.get(i).getId().equals(id)) {
                i++;
            }
             if(i < productos.size()) {
                prodPorID = this.productos.get(i);
                System.out.println("El producto " + prodPorID.getId() + " es: " + prodPorID);
            }
            return prodPorID;
        }
        
        public Producto eliminarProducto(String id) {
            Producto prodABorrar = buscarProductoPorID(id);
            this.productos.remove(prodABorrar);
            System.out.println("Se elimino el producto: " + prodABorrar + ".");
            System.out.println("Lista de productos actualizada: " + productos);
            return prodABorrar;
        }
        
        public Producto actualizarStock(String id, int nuevaCantidad) {
            Producto prodStock = buscarProductoPorID(id);
            prodStock.setCantidad(nuevaCantidad);
            System.out.println("Se actualizo el stock de " + prodStock.getId() + " a " + prodStock.getStock() + ".");
            return prodStock;
        }
        
        public ArrayList<Producto> filtrarPorCategoria(CategoriaProducto categoria) {
            ArrayList<Producto> prodPorCategoria = new ArrayList<>();
            for (Producto producto : productos) {
                if (producto.getCategoria() == (categoria)) {
                    prodPorCategoria.add(producto);                   
                }
            }
            System.out.println("Los productos de la categoria " + categoria + " son: " + prodPorCategoria);
            return prodPorCategoria;
        }
                 
        public int obtenerTotalStock() {
            int totalStock = 0;
            for (Producto producto : productos) {
                totalStock += producto.getStock();
            }
            System.out.println("El stock total es: " + totalStock + " items.");
            return totalStock;
        }
        
        public Producto obtenerProductoConMayorStock() {
            Producto prodMayorStock = null;
            int stockMax = -1;
            for (Producto producto : productos) {
                if (producto.getStock() > stockMax) {
                    stockMax = producto.getStock();
                    prodMayorStock = producto;
                }
            }
            System.out.println("El producto con mayor stock es: " + prodMayorStock + " con " + stockMax + " items.");
            return prodMayorStock;
        }
//        
        public ArrayList<Producto> filtrarProductosPorPrecio(double min, double max) {
            ArrayList<Producto> prodPorPrecio = new ArrayList<>();
            for (Producto producto : productos) {
                if (producto.getPrecio() >= min && producto.getPrecio() <= max) {
                    prodPorPrecio.add(producto);
                }
            }
            System.out.println("Productos con precios entre " + min + " y " + max + ": " + prodPorPrecio);
            return prodPorPrecio;
        }
        
        public void mostrarCategoriasDisponibles() {
            System.out.println("Categorias disponibles: ");
            for (Producto producto : productos) {
                System.out.println(producto.getCategoria());
            }
        }

    @Override
    public String toString() {
        return "Inventario{" + "productos=" + productos + '}';
    }
        
        
}
