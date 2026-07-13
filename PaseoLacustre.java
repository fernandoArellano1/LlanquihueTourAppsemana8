package model;

public class PaseoLacustre extends ServicioTuristico {
    private String tipoEmbarcacion;

    public PaseoLacustre(String nombre, int duracionHoras, String tipoEmbarcacion) {
        super(nombre, duracionHoras);
        this.tipoEmbarcacion = tipoEmbarcacion;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("--- Paseo Lacustre ---");
        System.out.println("Nombre: " + super.getNombre());
        System.out.println("Duración: " + super.getDuracionHoras() + " horas");
        System.out.println("Embarcación: " + tipoEmbarcacion);
    }
}