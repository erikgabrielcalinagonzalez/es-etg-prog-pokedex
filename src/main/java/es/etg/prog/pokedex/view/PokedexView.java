package es.etg.prog.pokedex.view;

import java.util.Scanner;

public class PokedexView {

    private Scanner sc = new Scanner(System.in);

    public void mostrarMenu() {
        boolean salir = false;
        int respuesta = 0;
        while (salir == false) {
            System.out.println("Menu de pokedex:");
            System.out.println("1. Dar nombre de Pokemon");
            System.out.println("2. Dar numero de Pokedex");
            System.out.println("3. Salir");
            System.out.println();

            System.out.print("Escoja una opcion:");
            sc = new Scanner(System.in);
            respuesta = sc.nextInt();
            if (respuesta < 1) {
                System.out.println("Escoga una opción adecuada.");

            } else if (respuesta > 3) {
                System.out.println("Escoga una opción adecuada.");

            } else if (respuesta == 1) {
                System.out.print("Diga nombre de pokemon:");
                System.out.println(leerString());

            } else if (respuesta == 2) {
                System.out.print("Diga numero de pokedex: ");
                System.out.println(leerEntero());

            } else if (respuesta == 3) {
                salir = true;
            }
        }
    }

    public String leerString() {
        String devolver;
        sc = new Scanner(System.in);
        devolver = sc.nextLine();
        return devolver;
    }

    public int leerEntero() {
        int devolver;
        sc = new Scanner(System.in);
        devolver = sc.nextInt();
        return devolver;
    }
}
