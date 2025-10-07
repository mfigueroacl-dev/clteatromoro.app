package cl.teatromoro.modelo;

public class Descuento {
    private String tipoCliente;
    private double porcentaje;

    public Descuento(String tipoCliente, double porcentaje) {
        this.tipoCliente = tipoCliente;
        this.porcentaje = porcentaje;
    }

    public String getTipoCliente() { return tipoCliente; }
    public void setTipoCliente(String tipoCliente) { this.tipoCliente = tipoCliente; }
    public double getPorcentaje() { return porcentaje; }
    public void setPorcentaje(double porcentaje) { this.porcentaje = porcentaje; }
}
