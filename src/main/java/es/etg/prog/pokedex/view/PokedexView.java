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
            try {
                respuesta = sc.nextInt();
            } catch (Exception e) {
                System.out.println("ERROR Escoja con un nuemro.");
            }
            
            switch (respuesta) {
                case 1:
                    try {
                        System.out.print("Diga nombre de pokemon:");
                        System.out.println(leerString());
                    } catch (Exception e) {
                        System.out.println("ERROR De un nombre valido.");
                    }
                    
                    break;
                case 2:
                    try {
                        System.out.print("Diga numero de pokedex: ");
                        System.out.println(leerEntero());
                    } catch (Exception e) {
                        System.out.println("ERROR De un numero valido.");
                    }
                    
                    break;
                case 3:
                    salir = true;
                    break;
                default:
                    break;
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
