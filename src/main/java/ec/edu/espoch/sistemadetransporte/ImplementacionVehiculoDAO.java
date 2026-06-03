package ec.edu.espoch.sistemadetransporte;

import java.util.ArrayList;
import java.util.List;

public class ImplementacionVehiculoDAO implements DAOVehiculo {

    private List<Vehiculo> listaVehiculos;

    public ImplementacionVehiculoDAO() {
        this.listaVehiculos = new ArrayList<>();
    }

    @Override
    public void crearVehiculo(Vehiculo nuevoVehiculo) {
        listaVehiculos.add(nuevoVehiculo);
        System.out.println("Vehículo registrado en el sistema.");
    }

    @Override
    public List<Vehiculo> obtenerTodos() {
        return listaVehiculos;
    }
}
