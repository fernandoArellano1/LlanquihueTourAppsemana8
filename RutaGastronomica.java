package model;

public class RutaGastronomica extends ServicioTuristico {
    private String tipoComida;

    public RutaGastronomica(String nombre, int duracionHoras, String tipoComida) {
        super(nombre, duracionHoras);
        this.tipoComida = tipoComida;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("--- Ruta Gastronómica ---");
        System.out.println("Nombre: " + super.getNombre());
        System.out.println("Duración: " + super.getDuracionHoras() + " horas");
        System.out.println("Especialidad: " + tipoComida);
    }
}