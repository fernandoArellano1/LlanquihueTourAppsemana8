package model;

public class ServicioTuristico {
    private String nombre;
    private int duracionHoras;

    public ServicioTuristico(String nombre, int duracionHoras) {
        this.nombre = nombre;
        this.duracionHoras = duracionHoras;
    }

    public String getNombre() { return nombre; }
    public int getDuracionHoras() { return duracionHoras; }

    // Método que será sobrescrito (Polimorfismo)
    public void mostrarInformacion() {
        System.out.println("--- Servicio Turístico ---");
        System.out.println("Nombre: " + nombre);
        System.out.println("Duración: " + duracionHoras + " horas");
    }
}