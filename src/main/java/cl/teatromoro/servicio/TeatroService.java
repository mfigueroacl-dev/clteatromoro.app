package cl.teatromoro.servicio;

import cl.teatromoro.modelo.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.time.LocalDate;

public class TeatroService {
    private ArrayList<Cliente> clientes = new ArrayList<>();
    private ArrayList<Asiento> asientos = new ArrayList<>();
    private ArrayList<Evento> eventos = new ArrayList<>();
    private HashMap<String, Descuento> descuentos = new HashMap<>();
    private int idVentaCounter = 1;

    public TeatroService(int cantidadAsientos) {
        for (int i = 1; i <= cantidadAsientos; i++) {
            asientos.add(new Asiento(i));
        }
        descuentos.put("Estudiante", new Descuento("Estudiante", 0.10));
        descuentos.put("Tercera Edad", new Descuento("Tercera Edad", 0.15));
    }

    public boolean venderEntrada(int idEvento, int numAsiento, Cliente cliente, double precioBase) {
        Asiento asiento = buscarAsiento(numAsiento);
        if (asiento == null || !asiento.isDisponible()) return false;

        double descuento = calcularDescuento(cliente);
        double montoFinal = precioBase * (1 - descuento);

        Venta venta = new Venta(idVentaCounter++, asiento, cliente, LocalDate.now(), montoFinal);
        Evento evento = buscarEvento(idEvento);
        if (evento == null) return false;

        asiento.ocuparAsiento();
        clientes.add(cliente);
        evento.agregarVenta(venta);

        return true;
    }

    private Asiento buscarAsiento(int num) {
        for (Asiento a : asientos) if (a.getNumero() == num) return a;
        return null;
    }

    private double calcularDescuento(Cliente cliente) {
        Descuento d = descuentos.get(cliente.getTipo());
        return (d != null) ? d.getPorcentaje() : 0.0;
    }

    private Evento buscarEvento(int idEvento) {
        for (Evento e : eventos) if (e.getIdEvento() == idEvento) return e;
        return null;
    }

    public void agregarEvento(Evento e) { eventos.add(e); }
}
