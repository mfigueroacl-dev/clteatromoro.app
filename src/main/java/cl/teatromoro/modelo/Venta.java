package cl.teatromoro.modelo;

import java.time.LocalDate;

public class Venta {
    private int idVenta;
    private Asiento asiento;
    private Cliente cliente;
    private LocalDate fecha;
    private double monto;

    public Venta(int idVenta, Asiento asiento, Cliente cliente, LocalDate fecha, double monto) {
        this.idVenta = idVenta;
        this.asiento = asiento;
        this.cliente = cliente;
        this.fecha = fecha;
        this.monto = monto;
    }

    public int getIdVenta() { return idVenta; }
    public void setIdVenta(int idVenta) { this.idVenta = idVenta; }
    public Asiento getAsiento() { return asiento; }
    public void setAsiento(Asiento asiento) { this.asiento = asiento; }
    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
    public double getMonto() { return monto; }
    public void setMonto(double monto) { this.monto = monto; }
}
