package ec.edu.espoch.sistemadetransporte;

public class Avion extends Vehiculo {

    @Override
    public void transportar() {
        System.out.println("El avión transporta productos grandes o internacionales de forma rápida por aire.");
    }
}

