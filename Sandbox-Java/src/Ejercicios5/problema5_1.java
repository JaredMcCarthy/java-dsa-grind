package Ejercicios5;

import java.util.Scanner;

public class problema5_1 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.printf("Ingrese un numero: ");
        int num = scanner.nextInt();

        for (int i = 1; i <= 10; i++) {
            System.out.println(num + " x " + i + " = " + num*i);
        }
    }
}

// PSEUCODIGO HABLADO POR MI MISMO
// Invocamos el scanner y lo creamos dentro.
// Pedimos al usuario un numero y guardamos en una variable entera.
// Iniciamos un for desde 1 menor o igual a 10
// mostramos dentro del for el numero, el indice del for y la multiplicacion.
//cerramos.