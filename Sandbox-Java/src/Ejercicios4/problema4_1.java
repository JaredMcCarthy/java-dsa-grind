package Ejercicios4;

import java.util.Scanner;

public class problema4_1 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int suma = 0, cantidad = 0, valor;
        double promedio;

        do {
            System.out.printf("Ingrese los numeros (0 Cancela) : ");
            valor = scanner.nextInt();
            if (valor != 0) {
                suma += valor;
                cantidad++;
            }
        } while (valor != 0); {
            promedio = suma / cantidad;
            System.out.println("Ingresaste " + cantidad  + " numeros.");
            System.out.println("Suma: " + suma  + " , " + "Promedio: " + promedio);
        }

        }

    }

