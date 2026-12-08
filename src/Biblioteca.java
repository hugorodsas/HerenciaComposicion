public class Biblioteca {
    //Creamos las variables (uno de ellos es un array)
    //y el constructor
    private String nombre;
    private Libro[] libros = new Libro[5];
    private int contador = 0;

    public Biblioteca(String nombre) {
        this.nombre = nombre;
    }
    //Creamos los metodos para agregar libros (guardarlos en el array)
    //y de mostrarlos
    public boolean agregarLibro(Libro libro) {

        if (contador == libros.length) {
            return false;
        }

        libros[contador] = libro;
        contador++;

        return true;
    }

    public void mostrarLibros() {

        System.out.println("Biblioteca: " + nombre);

        for (int i = 0; i < contador; i++) {
            System.out.println("- " + libros[i].getTitulo());
        }
    }
}
