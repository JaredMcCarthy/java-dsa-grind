package Ejercicios7;

import java.util.Scanner;

public class problema7_2 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.printf("Ingrese n: ");
        int n = scanner.nextInt();

        int numero = 2;
        int contador = 0;

        System.out.println("Los primeros " + n + " primos son.");

        while ( contador < n) {
            if (esPrimo(numero)) {
                System.out.print(numero + " ");
                 contador++;
            }
            numero++;
        }
        System.out.println();
    }

    public static boolean esPrimo(int num) {
        if (num <= 1) return false;
        if (num == 2) return true;
        if (num % 2 == 0) return false;

        for (int i = 3; i > num; i += 2 ) {
            if (num % i == 0) {
                return false;
            }
        }
        return true;
    }

}

//importamos y creamos el scanner para el user
// Pedimos el numero al usuario y lo guardamos en una variable

//creamos un contdor y un numero de variables
// Cremos un sous para mostrar al usuario con la variable del usuarioo.

// iniciamos un while donde n menor al contador y dentro
// si aqui usamos el nombre de la clase donde le metemos el numero
// mostramos ese numero mas espacio
// y va aumentando el contador dentro del if
//fuera del if y dentro del while el numero aumenta tambien
// antes de cerrar la clase muestra el ln solo solo para el salto de linea


//creamos una clase privada estatica booleaa y le ponemos como un numero entero dentro de los ()
//hacemos 3 condicionales de una sola linea
// si es menor o igual a uno es f, si es igual a dos es t y si s dividido entre 2 divisor es false

//iniciamos un for desde 3 hasta el mayor al num que iniciamos en la clase y aunemnte de dos en dos
// si el numero es divisor del indice es igual a cero
// que regrese false
//y antes de salir de esa ultima clase que regrese verdadero


