package model;

public class PlantaProceso extends UnidadOperativa {
    private double capacidadProceso;
    private String tipoProceso;

    public PlantaProceso(String nombre, String comuna, double capacidadProceso, String tipoProceso) {
        super(nombre, comuna);
        this.capacidadProceso = capacidadProceso;
        this.tipoProceso = tipoProceso;
    }

    public double getCapacidadProceso() {
        return capacidadProceso;
    }

    public void setCapacidadProceso(double capacidadProceso) {
        this.capacidadProceso = capacidadProceso;
    }

    public String getTipoProceso() {
        return tipoProceso;
    }

    public void setTipoProceso(String tipoProceso) {
        this.tipoProceso = tipoProceso;
    }

    @Override
    public void mostrarInformacion(){
        System.out.println("PlantaProceso: nombre: " + getNombre() + ", comuna: " + getComuna() + ", capacidadProceso: " + capacidadProceso + ", tipoProceso: " + tipoProceso);
    }

    @Override
    public String toString() {
        return "PlantaProceso -> nombre: " + getNombre() + ", comuna: " + getComuna() + ", capacidadProceso: " + capacidadProceso + ", tipoProceso: " + tipoProceso;
    }
}
