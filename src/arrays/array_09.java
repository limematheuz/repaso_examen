package arrays;

import java.util.Scanner;

public class array_09 {
    void main(){
        Scanner sc = new Scanner(System.in);

        int[] array = new int[5];

        int[] arrayCopia = new int[5];

        for (int i = 0; i < array.length; i++) {
            System.out.println("Inserta un numero: ");
            array[i] = sc.nextInt();
        }

        for (int i = 0; i < array.length; i++) {
            arrayCopia[i] = array[i];
        }

        for (int i = 0; i < arrayCopia.length; i++) {
            arrayCopia[i] = arrayCopia[i] * 2;
        }

        for (int i = 0; i < array.length; i++) {
            System.out.println("Array original: " + array[i]);
        }

        System.out.println();

        for (int i = 0; i < arrayCopia.length; i++) {
            System.out.println("El final: " + arrayCopia[i]);
        }
    }
}

//"Llegeix 5 enters en un array original. Crea un segon array copia de 5 caselles i copia-hi els elements amb un bucle. Després, en un altre recorregut, multiplica per 2 cada element de copia. Mostra els dos arrays: original ha de conservar les dades llegides."