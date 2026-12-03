package Ejercicios7;

import java.util.Random;
import java.util.Scanner;

public class problema7_1 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int intentos = 0;
        boolean salir = false;

        Random random = new Random();
        int numeroRand = random.nextInt(1, 100);

        System.out.println("ADIVINA EL NUMERO WEY! ");
        do {
            System.out.printf("Adivina (1 - 100): ");
            int numero = scanner.nextInt();

            if (numero > numeroRand) {
                System.out.println("Mas bajo.");
                intentos++;
            } else if (numero < numeroRand) {
                System.out.println("Mas alto.");
                intentos++;
            } else if (numero == numeroRand) {
                intentos++;
                System.out.println("Correcto! Lo lograste en " + intentos + " intentos.");
                salir = true; //este va para que cierre el programa al encontrar el numero, cambia a true de salir.
            }
        } while(salir != true); {
            scanner.close();
        }
    }
}