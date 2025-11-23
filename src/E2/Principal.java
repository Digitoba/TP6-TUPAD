
package E2;


public class Principal {


    public static void main(String[] args) {
        Biblioteca bibl1 = new Biblioteca("Moreno");
        Autor aut1 = new Autor("123", "Omar", "Argentino");
        
        bibl1.agregarLibro("123", "Locos", 1995, aut1);
        bibl1.agregarLibro("234", "Diario del Futuro", 1984, aut1);
        
        bibl1.listarLibros();
        
        bibl1.buscarLibroPorIsbn("234");
        
        bibl1.eliminarLibro("123");
        
        bibl1.listarLibros();
    }
    
}
