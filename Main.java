package ui;

import data.GestorEntidades;
import model.GuiaTuristico;
import model.Vehiculo;

import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {
        GestorEntidades gestor = new GestorEntidades();

        JOptionPane.showMessageDialog(null, "Bienvenido al Gestor de Entidades de Llanquihue Tour");

        // 1. Ingreso visual para Guía Turístico
        String nombreGuia = JOptionPane.showInputDialog("Ingrese el nombre del Guía Turístico:");
        String idiomaGuia = JOptionPane.showInputDialog("Ingrese el idioma principal del guía (ej. Inglés):");
        gestor.agregarEntidad(new GuiaTuristico(nombreGuia, idiomaGuia));

        // 2. Ingreso visual para Vehículo
        String modeloVehiculo = JOptionPane.showInputDialog("Ingrese el modelo del Vehículo:");
        String patenteVehiculo = JOptionPane.showInputDialog("Ingrese la patente del Vehículo:");
        gestor.agregarEntidad(new Vehiculo(modeloVehiculo, patenteVehiculo));

        // Mensaje de éxito
        JOptionPane.showMessageDialog(null, "¡Datos guardados con éxito!\nRevisa la consola de IntelliJ para ver el resumen detallado y la validación de tipos.");

        // Procesar y mostrar la información (se verá abajo en la consola)
        gestor.procesarEntidades();
    }
}