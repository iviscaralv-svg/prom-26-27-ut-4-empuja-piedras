package edu.masanz.da.ut4.vista.consola;

import java.util.Scanner;

public class GUI {

    static Scanner input = new Scanner(System.in);

    public static void mostrarTitulo() {
        System.out.println("PROYECTO UT4");
    }

    public static void mostrarMenu() {
        System.out.println("""
                Opciones disponibles:
                    W. Mover arriba
                    A. Mover izquierda
                    S. Mover abajo
                    D. Mover derecha
                    0. Salir
                
                """);
    }

    public static void mostrarCasilla(String simbolo) {
        System.out.print("[" + simbolo + "]");
    }

    public static void nuevaLinea() {
        System.out.println();
    }

    public static void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    public static String pedirAccion() {
        System.out.print("Introduce una acción: ");
        String inputString = input.nextLine().toUpperCase();
        if (inputString.isBlank()) {
            return "0";
        }
        return inputString;
    }
}
