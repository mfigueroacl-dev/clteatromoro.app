package cl.teatromoro.modelo;

import java.util.ArrayList;

public class Evento {
    private int idEvento;
    private String nombre;
    private ArrayList<Venta> Ventas;

    public Evento(int idEvento, String nombre) {
        this.idEvento = idEvento;
        this.nombre = nombre;
        Ventas = new ArrayList<>();
    }

    public int getIdEvento() { return idEvento; }
    public void setIdEvento(int idEvento) { this.idEvento = idEvento; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public ArrayList<Venta> getVentas() { return Ventas; }
    public void agregarVenta(Venta venta) {
        Ventas.add(venta);
    }
}
