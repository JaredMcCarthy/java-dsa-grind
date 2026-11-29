package Ejercicios5;

import java.util.Scanner;

public class problema5_1 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int valor, suma = 0, cantidad = 0;
        double promedio;

        do {
            System.out.printf("ingres los numeros (0 cancela) : ");
            valor = scanner.nextInt();
            if (valor != 0){
                suma += valor;
                cantidad++;
            }
        } while (valor != 0); {
            promedio = suma / cantidad;
            System.out.println("Ingresaste " + cantidad + "numeros.");
            System.out.println("Suma: " + suma + " , " + "Promedio: " + promedio);
        }
        }

    }

