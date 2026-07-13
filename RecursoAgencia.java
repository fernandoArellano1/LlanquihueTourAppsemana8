package model;

public abstract class RecursoAgencia implements Registrable {
    protected String nombre;

    public RecursoAgencia(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }
}