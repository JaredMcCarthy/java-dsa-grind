package Ejercicios7;

import java.util.Scanner;


public class problema7_3 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.printf("Ingrese n: ");
        int n = sc.nextInt();

        int copia = n, contador = 0, suma = 0, invertido = 0;

        while (copia > 0) {
            int digito = copia % 10;
            suma += digito;
            invertido = invertido * 10 + digito;
            copia /= 10;
            contador++;
        }
        System.out.println("Contador: " + contador + " | " + " Suma: " + suma + " | " + "invertido: " + invertido);
    }

}

// PSEUCODIGO
//IMPORTAMOS EL SCANNER E INVOCAMOS AL SCANNER EN LA FUNCION
//PEDIMOS AL USUARIO EL NUMERO Y GUARDAMOS EN VARIABLE
//EN UNA VARIABLE METEMOS EL NUMERO DEL USUARIO Y CREAMOS LAS 3 VARIABLES PARA MOSTRAR S - C - I

// MIENTRAS COPIA SEA MAYOR A 0 QUE SE EJECUTE ESTO:
// creamos una variable nueva para los digitos que guardara la variable general divisor del 10.
// luego a digito le sumara la variable de suma.
// USANDO LA VARIABLE INVERTIDO METEMOS DENTRO LA MISMA VARIABLE MULTIPLICANDO 10 MAS LOS DIGITOS
// DESPUES A LA VARIABLE INICIAL USAMOS /= DE DIEZ COMO PIDE EL EJERCICIO
//DE ULTIMO QUE NUESTRO CONTADOR INICIAL VAYA AUMENTANDO
//FUERA DEL WHILE MOSTRAMOS EL MENSAJE.