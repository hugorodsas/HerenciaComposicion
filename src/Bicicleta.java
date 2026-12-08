public class Bicicleta {
    //Creamos las variables y el constructor
    private String marca;
    private Rueda delantera;
    private Rueda trasera;

    public Bicicleta(String marca, double diametroRuedas) {
        this.marca = marca;
        this.delantera = new Rueda(diametroRuedas);
        this.trasera = new Rueda(diametroRuedas);
    }
    //Hacemos el metodo de mostrarInformacion
    public void mostrarInformacion() {
        System.out.println("Bicicleta: " + marca);
        System.out.println("Rueda delantera: " + delantera.getDiametro());
        System.out.println("Rueda trasera: " + trasera.getDiametro());
    }
}
