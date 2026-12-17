package arrays;

import java.util.Scanner;

public class array_01 {
    void main() {
        Scanner sc = new Scanner(System.in);

//        int[] array = new int[5];
//
//        for (int i = 0; i < array.length; i++) {
//            System.out.println("Escribe un numero: ");
//            array[i] = sc.nextInt();
//
//        }
//
//        for (int i = 0; i < array.length; i++) {
//            System.out.println("El contenido es: " + i + ": " + array[i]);
//        }
//
//        System.out.println(array.length + " es la longitud del array");
//        System.out.println("valor de la primera posicion: " + array[0]);
//        System.out.println("el valor de la ultima posicion: " + array[array.length -1]);

        System.out.println("Introduce cuantas veces quieres que se repita el bucle: ");
        int veces = sc.nextInt();


        int[] array = new int[veces];

        for (int i= 0; i < array.length; i ++){
            System.out.println("Introduce un numero: ");
            array[i] = sc.nextInt();
        }

        for (int i= 0; i < array.length; i ++){
            System.out.println(i + ": " + "[" + array[i] + "]");
        }

        System.out.println("\nLongitud del array: " + array.length);
        System.out.println("PRIMERA POSICION: " + array[0]);
        System.out.println("Ultima posicion: " + array[array.length -1]);

    }
}


//"Llegeix 5 enters i desa'ls en un array de 5 caselles. Quan hagis acabat de llegir-los tots, recorre l'array amb un altre bucle i mostra cada índex amb el valor corresponent. Finalment, mostra la longitud de l'array, el primer valor i l'últim."