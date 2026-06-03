package ec.edu.espoch.sistemadetransporte;

import java.util.List;

public class SistemaDeTransporte {

    public static void main(String[] args) {
        System.out.println("--- INICIANDO SISTEMA GESTION VEHICULAR ---");

        DAOVehiculo dao = new ImplementacionVehiculoDAO();

        // Crear los vehículos
        Vehiculo miCarro = new Carro();
        miCarro.setMarca("Toyota");

        Vehiculo miMoto = new Moto();
        miMoto.setMarca("Yamaha");

        Vehiculo miAvion = new Avion();
        miAvion.setMarca("Boeing");

        // Guardarlos usando la interfaz
        dao.crearVehiculo(miCarro);
        dao.crearVehiculo(miMoto);
        dao.crearVehiculo(miAvion);

        // Obtener todos los vehículos guardados en la lista
        List<Vehiculo> lista = dao.obtenerTodos();

        // Recorrer la lista para ver la magia en acción
        for (Vehiculo vehiculo : lista) {
            System.out.println("\nMarca del Vehículo: " + vehiculo.getMarca());

            vehiculo.transportar();

            double distancia = vehiculo.calcularDistancia(80.0, 2.5);
            System.out.println("Distancia calculada (80 km/h por 2.5h): " + distancia + " km");
        }

        System.out.println("\n--- FIN ---");
    }

}
