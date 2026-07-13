package model;

public class ColaboradorExterno extends RecursoAgencia {
    private String servicioPrestado;

    public ColaboradorExterno(String nombre, String servicioPrestado) {
        super(nombre);
        this.servicioPrestado = servicioPrestado;
    }

    @Override
    public void mostrarResumen() {
        System.out.println("Colaborador: " + nombre + " | Servicio: " + servicioPrestado);
    }
}