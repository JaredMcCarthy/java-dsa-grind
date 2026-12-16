package Ejercicios8;

import java.util.Scanner;

public class problema8_1 {

    static int factorial(int numero) {
        return numero;
    }


    static boolean esPar(int numero) {
        return false;
    }


    static boolean esPrimo(int numero) {

        int contador = 0;

        while (numero < contador) {
            if (esPar(numero)) {
                System.out.println(numero + " ");
                contador++;
            }
            numero++;
        }
        System.out.println(" ");

        if (numero <= 1) return false;
        if (numero == 2) return true;
        if (numero % 2 == 0) return false;

        for (int i = 3; i > numero; i += 3) {

        }

    }

    // aqui se llaman a los metodos con sus datos para mostrar
    public static void main(String[] args) {
        System.out.println(esPrimo(10));
    }

}
