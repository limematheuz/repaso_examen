package arrays;

import java.util.Scanner;

public class array_10 {
    void main() {
        Scanner sc = new Scanner(System.in);

        int[] a = new int[5];
        int[] b = new int[5];
        int[] resultado = new int[5];

        for (int i = 0; i < a.length; i++) {
            System.out.println("Introduce un numero para A: ");
            a[i] = sc.nextInt();
        }

        for (int i = 0; i < b.length; i++) {
            System.out.println("Introduce un numero para B: ");
            b[i] = sc.nextInt();
        }

        for (int i = 0; i < resultado.length; i++) {
            resultado[i] = a[i] + b[i];
        }

        for (int i = 0; i < 5; i++) {
            System.out.println("A: " + a[i]);
            System.out.println("B: " + b[i]);
            System.out.println("Resultado: " + resultado[i]);
        }
    }
}


//"Llegeix 5 enters en un array a i, després, 5 enters en un array b. Crea un tercer array resultat, també de 5 caselles. Cada casella de resultat ha de contenir la suma dels valors de a i b que tenen aquell mateix índex. Mostra els tres arrays sense modificar els dos primers."