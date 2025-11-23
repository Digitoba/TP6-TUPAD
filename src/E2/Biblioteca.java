
package E2;

import java.util.ArrayList;

public class Biblioteca {
    
    private String nombre;
    private ArrayList<Libro> libros;

    public Biblioteca(String nombre) {
        this.nombre = nombre;
        this.libros = new ArrayList<>();
    }
    
    public void agregarLibro(String isbn, String titulo, int anioPublicacion, Autor autor) {
        libros.add(new Libro(isbn, titulo, anioPublicacion, autor)); 
    }
    
    public void listarLibros() {
        System.out.println("LISTADO DE LIBROS: ");
        for (Libro libro : libros) {
            System.out.println(libro);
        }
    }
    
    public Libro buscarLibroPorIsbn(String isbn) {
        Libro libroPorIsbn = null;
        int i = 0;
        while (i < libros.size() && !this.libros.get(i).getIsbn().equals(isbn)) {
            i++;
        }
        if(i < libros.size()) {
            libroPorIsbn = this.libros.get(i);
            System.out.println("El libro " + libroPorIsbn.getIsbn() + " es: " + libroPorIsbn);
        }
        return libroPorIsbn;
    }
    
    public Libro eliminarLibro(String isbn) {
        Libro libroABorrar = buscarLibroPorIsbn(isbn);
        this.libros.remove(libroABorrar);
        System.out.println("Se elimino el libro: " + libroABorrar + ".");
        return libroABorrar;
    }
     
}
