public class Moto extends Vehiculo {
    private int cilindrada;

    public Moto(String patente, int año, String dueño, int cilindrada) {
        super(patente, año, dueño);
        this.cilindrada = cilindrada;
    }

    @Override
    public double calcularImpuesto() {
        return cilindrada > 500 ? 1500 : 800;
    }

    @Override
    public void mostrarDatos() {
        super.mostrarDatos();
        System.out.println("Cilindrada: " + cilindrada + " cc");
    }
}