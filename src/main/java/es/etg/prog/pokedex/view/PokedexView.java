package es.etg.prog.pokedex.view;

import java.util.Scanner;

public class PokedexView {

    private static final String MENU="Menu de pokedex:%n\t%s. %s%n\t%s. %s%n\t%s. %s%n";
    private static final String MENU_OPCION_1="Dar nombre de Pokemon";
    private static final String MENU_OPCION_2="Dar numero de Pokedex";
    private static final String MENU_OPCION_3="Salir";

    private static final String MENU_PREGUNTA="Escoja una opcion:";
    private static final int OPCION_MENU_LEERSTRING=1;
    private static final int OPCION_MENU_LEERENTERO=2;
    private static final int OPCION_MENU_SALIR=3;

    private Scanner scanner = new Scanner(System.in);


    public void mostrarMenu() {
        int respuesta = 0;
        
        System.out.println(String.format(MENU, OPCION_MENU_LEERSTRING, MENU_OPCION_1, OPCION_MENU_LEERENTERO, MENU_OPCION_2, OPCION_MENU_SALIR, MENU_OPCION_3));
        System.out.print(MENU_PREGUNTA);
        scanner = new Scanner(System.in);
        try {
            respuesta = scanner.nextInt();
            switch (respuesta) {
                case 1:
                    System.out.print("Diga nombre de pokemon:");
                    System.out.println(leerString());
                    break;
                case 2:
                    System.out.print("Diga numero de pokedex: ");
                    System.out.println(leerEntero());
                    break;
                default:
                    break;
            }
        } catch (Exception e) {
            System.out.println("ERROR Introduzca un valor valido.");
        }
        
    }

    public String leerString() {
        String devolver;
        scanner = new Scanner(System.in);
        devolver = scanner.nextLine();
        return devolver;
    }

    public int leerEntero() {
        int devolver;
        scanner = new Scanner(System.in);
        devolver = scanner.nextInt();
        return devolver;
    }
}
