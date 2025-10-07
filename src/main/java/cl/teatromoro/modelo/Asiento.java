package cl.teatromoro.modelo;

public class Asiento {
    private int numero;
    private boolean disponible;

    public Asiento(int numero) {
        this.numero = numero;
        this.disponible = true;
    }

    public int getNumero() { return numero; }
    public void setNumero(int numero) { this.numero = numero; }
    public boolean isDisponible() { return disponible; }
    public void ocuparAsiento() { this.disponible = false; }
    public void liberarAsiento() { this.disponible = true; }
}
