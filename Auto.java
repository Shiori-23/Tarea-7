public class Auto extends Vehiculo {
    private int cantidadPuertas;

    public Auto(String patente, int año, String dueño, int cantidadPuertas) {
        super(patente, año, dueño);
        this.cantidadPuertas = cantidadPuertas;
    }

    @Override
    public double calcularImpuesto() {
        return 1000 + cantidadPuertas * 200;
    }

    @Override
    public void mostrarDatos() {
        super.mostrarDatos();
        System.out.println("Puertas: " + cantidadPuertas);
    }
}