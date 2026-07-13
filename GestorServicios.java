package data;

import model.ExcursionCultural;
import model.PaseoLacustre;
import model.RutaGastronomica;
import model.ServicioTuristico;

import java.util.ArrayList;
import java.util.List;

public class GestorServicios {
    private List<ServicioTuristico> listaServicios;

    public GestorServicios() {
        listaServicios = new ArrayList<>();
        cargarDatos();
    }

    // Carga de al menos 5 objetos de distintas subclases
    private void cargarDatos() {
        listaServicios.add(new RutaGastronomica("Sabores del Sur", 3, "Mariscos y Pescados"));
        listaServicios.add(new PaseoLacustre("Navegación Lago Todos los Santos", 4, "Catamarán"));
        listaServicios.add(new ExcursionCultural("Mitos de Chiloé", 5, "Español e Inglés"));
        listaServicios.add(new RutaGastronomica("Ruta de la Cerveza Artesanal", 2, "Cervezas y Embutidos"));
        listaServicios.add(new PaseoLacustre("Vuelta al Volcán Osorno", 6, "Lancha Rápida"));
    }

    public List<ServicioTuristico> obtenerServicios() {
        return listaServicios;
    }
}