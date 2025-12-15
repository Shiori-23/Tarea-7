public class Main {
    public static void main(String[] args) {
        Vehiculo[] vehiculos = {
            new Auto("ABC123", 2020, "Juan Pérez", 4),
            new Moto("XYZ789", 2021, "María López", 600),
            new Camion("LMN456", 2019, "Carlos Gómez", 5000)
        };

        for (Vehiculo v : vehiculos) {
            v.mostrarDatos();
            System.out.println("Impuesto: $" + v.calcularImpuesto());
            System.out.println("-------------------");
        }

        RegistroMunicipal registro = new RegistroMunicipal();
        for (Vehiculo v : vehiculos) {
            registro.agregarVehiculo(v);
        }

        System.out.println("Vehículos del año 2020:");
        for (Vehiculo v : registro.buscarPorAño(2020)) {
            v.mostrarDatos();
        }

        System.out.println("Vehículos de María López:");
        for (Vehiculo v : registro.buscarPorDueño("María López")) {
            v.mostrarDatos();
        }
    }
}