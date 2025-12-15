import java.util.ArrayList;
import java.util.List;

public class RegistroMunicipal {
    private List<Vehiculo> vehiculos = new ArrayList<>();

    public void agregarVehiculo(Vehiculo v) {
        vehiculos.add(v);
    }

    public List<Vehiculo> buscarPorAño(int año) {
        List<Vehiculo> resultado = new ArrayList<>();
        for (Vehiculo v : vehiculos) {
            if (v.getAño() == año) {
                resultado.add(v);
            }
        }
        return resultado;
    }

    public List<Vehiculo> buscarPorDueño(String dueño) {
        List<Vehiculo> resultado = new ArrayList<>();
        for (Vehiculo v : vehiculos) {
            if (v.getDueño().equalsIgnoreCase(dueño)) {
                resultado.add(v);
            }
        }
        return resultado;
    }
}