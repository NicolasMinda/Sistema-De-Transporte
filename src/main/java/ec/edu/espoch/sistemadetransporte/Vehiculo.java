package ec.edu.espoch.sistemadetransporte;

public abstract class Vehiculo {
//Atributos

    private String marca;
    private double capacidadCarga;
//Métodos 

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public double calcularDistancia(double velocidad) {
        return velocidad * 1.0;
    }

    public double calcularDistancia(double velocidad, double tiempo) {
        return velocidad * tiempo;
    }

    public double calcularDistancia(double velocidad, double tiempo, double eficiencia) {
        return (velocidad * tiempo) * eficiencia;
    }

    public abstract void transportar();
}
