package Ejercicios5;

import java.util.Random;
import java.util.Scanner;

public class problema5_2 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("=== MENU ===");
        System.out.println("1. Saludar");
        System.out.println("2. Numero aleatorio");
        System.out.println("3. Salir");

        int opc;

        do {
            System.out.printf("Opcion: ");
            opc = scanner.nextInt();
            if (opc == 3) {
                break;
            }
        } while (opc != 3); {
            Random rand = new Random();
            int numero = rand.nextInt(100);
            System.out.println("Tu numero es: " + numero);
        }
    }
}
