package Ejercicios5;

import com.sun.source.doctree.EscapeTree;

import java.util.Scanner;
import java.util.Random;

public class problema5_2 {
    public static void main(String[] args) {

        boolean salir = false;
        Scanner scanner = new Scanner(System.in);

        do {
            System.out.println("=== MENU ===");
            System.out.println("1. Saludar");
            System.out.println("2. Numero aleatorio");
            System.out.println("3. Salir");
            System.out.println("Opcion: ");
            int opc = scanner.nextInt();

            if (opc == 1) {
                System.out.println("Saludos viajero ;)");
            } else if ( opc == 2) {
                Random rand = new Random();
                int numero = rand.nextInt(101);
                System.out.println("Tu numero es: " + numero);
            } else if ( opc == 3) {
                System.out.println("Saliendo del programa.");
                salir = true;
            } else {
                System.out.println("Solamente hay 3 Opciones.");
            }
        } while (!salir); {
            scanner.close();
        }


    }
}
