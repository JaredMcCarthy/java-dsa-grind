package Ejercicios7;

import java.util.Random;
import java.util.Scanner;

public class problema7_1 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int intentos = 0;
        boolean salir = false;

        Random rand = new Random();
        int numeRand = rand.nextInt(1, 101);

        System.out.println("Adivina el numero WEY");

        do {
            System.out.printf("Adivina (1 - 100): ");
            int numero = scanner.nextInt();

            if (numero > numeRand) {
                System.out.println("Mas bajo.");
                intentos++;
            } else if (numero < numeRand) {
                System.out.println("Mas alto.");
                intentos++;
            } else if (numero == numeRand) {
                intentos++;
                System.out.println("Correcto! Lograste en " + intentos + " intentos. ");
                salir = true;
            }
        } while (salir != true); {
            scanner.close();
        }
    }
}