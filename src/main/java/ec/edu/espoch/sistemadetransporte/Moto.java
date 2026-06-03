package ec.edu.espoch.sistemadetransporte;

public class Moto extends Vehiculo {

    @Override
    public void transportar() {
        System.out.println("La moto transporta productos pequeños rápidamente en áreas urbanas.");
    }
}
