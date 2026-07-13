package model;

public class GuiaTuristico extends RecursoAgencia {
    private String idioma;

    public GuiaTuristico(String nombre, String idioma) {
        super(nombre);
        this.idioma = idioma;
    }

    @Override
    public void mostrarResumen() {
        System.out.println("Guía Turístico: " + nombre + " | Idioma: " + idioma);
    }

    // Este método lo usaremos luego para validar el tipo de objeto
    public void asignarTour() {
        System.out.println("Asignando un nuevo tour al guía " + nombre + "...");
    }
}