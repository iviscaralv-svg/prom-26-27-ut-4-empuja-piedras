package es.masanz.ut4.examen;

public class Cliente {
    private String nombre;
    private String apellido;
    private String compra1, compra2, compra3;

    public Cliente() {
        this.nombre = Util.obtenerPalabraAleatoria(Util.NOMBRES);
        this.apellido = Util.obtenerPalabraAleatoria(Util.APELLIDOS);
    }

    public boolean comprar(String producto) {

    }
}
