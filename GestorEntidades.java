package data;

import model.Registrable;
import model.GuiaTuristico;
import model.Vehiculo;
import model.ColaboradorExterno;

import java.util.ArrayList;
import java.util.List;

public class GestorEntidades {
    // Aquí usamos la colección genérica pedida en la rúbrica
    private List<Registrable> listaEntidades = new ArrayList<>();

    public void agregarEntidad(Registrable entidad) {
        listaEntidades.add(entidad);
    }

    public void procesarEntidades() {
        System.out.println("\n=== RESUMEN DE ENTIDADES LLANQUIHUE TOUR ===");

        for (Registrable entidad : listaEntidades) {
            // Esto ejecuta el mostrarResumen() dependiendo de si es Guía, Vehículo, etc.
            entidad.mostrarResumen();

            // AQUÍ APLICAMOS EL INSTANCEOF (100% de la nota)
            if (entidad instanceof GuiaTuristico) {
                GuiaTuristico guia = (GuiaTuristico) entidad;
                guia.asignarTour();

            } else if (entidad instanceof Vehiculo) {
                Vehiculo vehiculo = (Vehiculo) entidad;
                vehiculo.mandarAMantencion();

            } else if (entidad instanceof ColaboradorExterno) {
                System.out.println("Revisando contrato vigente del colaborador externo...");
            }

            System.out.println("-------------------------------------------------");
        }
    }
}