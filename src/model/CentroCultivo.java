package model;

public class CentroCultivo extends UnidadOperativa {
    private double toneladasProducion;
    private String producto;

    public CentroCultivo(String nombre, String comuna, double toneladasProducion, String producto) {
        super(nombre, comuna);
        this.toneladasProducion = toneladasProducion;
        this.producto = producto;
    }

    public double getToneladasProducion() {
        return toneladasProducion;
    }

    public void setToneladasProducion(double toneladasProducion) {
        this.toneladasProducion = toneladasProducion;
    }

    public String getProducto() {
        return producto;
    }

    public void setProducto(String producto) {
        this.producto = producto;
    }

    @Override
    public void mostrarInformacion(){
        System.out.println("CentroCultivo: nombre: " + getNombre() + ", comuna: " + getComuna() + " " + producto + ", toneladasProducion: " + toneladasProducion);
    }

    @Override
    public String toString() {
        return "CentroCultivo -> nombre: " + getNombre() + ", comuna: " + getComuna() + " " + producto + ", toneladasProducion: " + toneladasProducion;
    }
}
