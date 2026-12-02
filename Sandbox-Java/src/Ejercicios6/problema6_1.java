package Ejercicios6;

import java.util.Scanner;

public class problema6_1 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.printf("n: ");
        int n = scanner.nextInt();

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i-i; j++) {
                System.out.print(" ");
            }
            for (int k = 1; k <= (i*2); k++) {
                System.out.print("*");
            }
            System.out.println();
        }

    }
}
