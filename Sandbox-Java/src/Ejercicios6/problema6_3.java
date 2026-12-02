package Ejercicios6;

import java.util.Scanner;

public class problema6_3 {
    static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.printf("n: ");
        int n = scanner.nextInt();

        for (int i = 1; i < n; i++) {
            int doble = i * 2;
            int cuadrado = i * i;

            System.out.printf("%4d %4d %4d%n", i , doble , cuadrado);
        }

    }
}
