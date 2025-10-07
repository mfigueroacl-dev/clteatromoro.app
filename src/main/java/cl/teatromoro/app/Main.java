// AUTOR: MICHAEL FIGUEROA //


// CLASE PRINCIPAL PARA EJECUTAR EL SISTEMA.

//LISTA DE CAMBIOS: SE AGREGÓ IDENTIIFICACION MEDIANTE RUT, EDAD Y NOMBRE.

// DESCUENTOS AUTOMATICOS EN BASE A TIPO DE VENTA.

package cl.teatromoro.app;

import cl.teatromoro.modelo.*;
import cl.teatromoro.servicio.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        TeatroService teatro = new TeatroService(100); // 100 asientos ejemplo
        Evento evento1 = new Evento(1, "Obra Teatro Moro");
        teatro.agregarEvento(evento1);

        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese nombre cliente:");
        String nombre = sc.nextLine();
        System.out.println("Ingrese RUT cliente:");
        String rut = sc.nextLine();
        System.out.println("Ingrese edad cliente:");
        int edad = sc.nextInt();
        sc.nextLine();
        System.out.println("Tipo (Estudiante/Tercera Edad/General):");
        String tipo = sc.nextLine();
        Cliente cliente = new Cliente(rut, nombre, edad, tipo);

        System.out.println("Ingrese asiento:");
        int numAsiento = sc.nextInt();
        double precio = 10000; // precio base ejemplo

        boolean ok = teatro.venderEntrada(1, numAsiento, cliente, precio);
        if (ok) {
            System.out.println("Venta realizada con descuento aplicado.");
        } else {
            System.out.println("Error en la venta (asiento ocupado o datos incorrectos).");
        }
    }
}
