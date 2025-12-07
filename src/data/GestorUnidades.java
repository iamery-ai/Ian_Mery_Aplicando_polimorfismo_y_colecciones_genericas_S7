package data;

import model.CentroCultivo;
import model.PlantaProceso;
import model.UnidadOperativa;

import java.util.ArrayList;
import java.util.List;

public class GestorUnidades {

    public List<UnidadOperativa> unidadesOperativas(){
        List<UnidadOperativa> unidadesOperativas = new ArrayList<>();
        unidadesOperativas.add(new CentroCultivo("Centro Norte", "Caldera", 100, "Alga"));
        unidadesOperativas.add(new CentroCultivo("Centro Sur", "Concepcion", 200, "Salmon"));
        unidadesOperativas.add(new PlantaProceso("Planta A", "Antofagasta", 50, "Limpieza"));
        unidadesOperativas.add(new PlantaProceso("Planta B", "Talca", 70, "Clasificacion"));
        unidadesOperativas.add(new PlantaProceso("Planta C", "Concepcion", 100, "Procesamiento"));
        return unidadesOperativas;
    }
}
