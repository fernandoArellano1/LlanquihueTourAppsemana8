package model;

public class ExcursionCultural extends ServicioTuristico {
    private String idiomaGuia;

    public ExcursionCultural(String nombre, int duracionHoras, String idiomaGuia) {
        super(nombre, duracionHoras);
        this.idiomaGuia = idiomaGuia;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("--- Excursión Cultural ---");
        System.out.println("Nombre: " + super.getNombre());
        System.out.println("Duración: " + super.getDuracionHoras() + " horas");
        System.out.println("Idioma del Guía: " + idiomaGuia);
    }
}