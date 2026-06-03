package ec.edu.espoch.sistemadetransporte;

import java.util.List;

public interface DAOVehiculo {
    void crearVehiculo(Vehiculo nuevoVehiculo);
    List<Vehiculo> obtenerTodos();
}