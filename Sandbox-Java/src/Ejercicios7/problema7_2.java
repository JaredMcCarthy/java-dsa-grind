package Ejercicios7;

import java.util.Scanner;

public class problema7_2 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.printf("Ingrese n: ");
        int n = scanner.nextInt();

        int contador = 0;
        int numero = 2; //el primero numero es 2

        System.out.println("Los primeros " + n + " numeros primos son: ");

        //bucle principal hasta encontrar n primos
        while (contador < n) {
            if (esPrimo(numero)) {
                System.out.print(numero + " ");
                contador++;
            }
            numero++;
        }
        System.out.println(); //salto de linea al final
    }

    //manera auxiliar de ver si un numero es primo
    private static boolean esPrimo(int num) {
        if (num <= 1) return false;
        if (num == 2) return true;
        if (num % 2 == 0) return false; //sacamos los pares

        //verificamos divisores hasta raiz cuadrada
        for (int i = 3; i * i <= num; i += 2) {
            if (num % i == 0) {
                return false;
            }
        }
        return true;
    }
}
