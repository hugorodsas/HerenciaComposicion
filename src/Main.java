public class Main {

    public static void main(String[] args) {
        //Hacemos el main para cada herencia

        Bicicleta bicicleta = new Bicicleta("Orbea", 28);

        bicicleta.mostrarInformacion();

        Biblioteca biblioteca = new Biblioteca("Biblioteca DAM");

        for (int i = 1; i <= 5; i++) {
            System.out.println(
                    "Añadido: " +
                            biblioteca.agregarLibro(new Libro("Libro " + i))
            );
        }

        System.out.println(
                "Sexto libro añadido: " +
                        biblioteca.agregarLibro(new Libro("Libro 6"))
        );

        biblioteca.mostrarLibros();
    }
}
