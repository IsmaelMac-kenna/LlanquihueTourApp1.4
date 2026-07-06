package data;

import model.ExcursionCultural;
import model.PaseoLacustre;
import model.RutaGastronomica;
import model.ServicioTuristico;

import java.util.ArrayList;
import java.util.List;

public class GestorServicio {

    //declaracion de polimorfismo
    private List<ServicioTuristico> lista = new ArrayList<>();

    public void cargarServicios() {
        //carga manual de 5 objetos
        lista.add(new RutaGastronomica("Sabores del Sur", 25000, "Cordero al palo"));
        lista.add(new RutaGastronomica("Ruta del Queso", 15000, "Lácteos artesanales"));
        lista.add(new ServicioTuristico("Tour Genérico", 10000));// Instancia base
        lista.add(new PaseoLacustre("Navegacion Lago Llanquihue", 30000, "Catamaran"));
        lista.add(new ExcursionCultural("Ruta de los Colonos",10000, "Parque cuarto centenario"));
    }

    public List<ServicioTuristico> getLista() {
        return lista;
    }
}

