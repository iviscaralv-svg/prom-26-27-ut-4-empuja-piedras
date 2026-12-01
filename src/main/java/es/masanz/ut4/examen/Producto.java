package es.masanz.ut4.examen;

import java.util.Random;

public class Producto {
    Random random = new Random();
    private String nombre;
    private int stock = -1;

    public Producto() {
        this.nombre = Util.obtenerPalabraAleatoria(Util.NOMBRES);
        this.stock = random.nextInt(5, 10);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }
}
