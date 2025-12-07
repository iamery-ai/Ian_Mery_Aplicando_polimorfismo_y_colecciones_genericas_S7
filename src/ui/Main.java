package ui;

import data.GestorUnidades;
import model.UnidadOperativa;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        GestorUnidades gestorUnidades = new GestorUnidades();
        List<UnidadOperativa> unidadesOperativas = gestorUnidades.unidadesOperativas();
        for (UnidadOperativa unidadOperativa : unidadesOperativas) {
            unidadOperativa.mostrarInformacion();
        }
    }
}