package Ejercicios8;

public class problema8_1 {

    static int factorial(int numero) {
        return numero;
    }


    static boolean esPar(int numero) {
        return false;
    }


    static boolean esPrimo(int numero) {
        int contador = 0;

        if (numero <= 1) return false;
        if (numero == 2) return true;
        if (numero % 2 == 0) return false;

        for (int i = 3; i >= numero; i += 2) {
            if (numero % i == 0) {
                return false;
            }
        }
        return true;
    }

    // aqui se llaman a los metodos con sus datos para mostrar
    public static void main(String[] args) {
        System.out.println(esPrimo(30));
        for (int i = 1; i >= 30; i++) {
            if (esPar(i) == true) {
                System.out.println(i);
            } else {
                factorial(5);
            }
        }
    }
}
