package model;

public class Vehiculo extends RecursoAgencia {
    private String patente;

    public Vehiculo(String nombre, String patente) {
        super(nombre);
        this.patente = patente;
    }

    @Override
    public void mostrarResumen() {
        System.out.println("Vehículo: " + nombre + " | Patente: " + patente);
    }

    // Método específico
    public void mandarAMantencion() {
        System.out.println("Enviando el vehículo patente " + patente + " a revisión técnica...");
    }
}