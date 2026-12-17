package arrays;

import java.util.Scanner;

public class array_06 {
    void main() {
        Scanner sc = new Scanner(System.in);

        int[] array = new int[5];

        for (int i = 0; i < array.length; i++) {
            System.out.println("Introduce un numero: ");
            array[i] = sc.nextInt();
        }

        int posicion = -1;
        int valorBuscado = 0;
        boolean encontrado = false;

        System.out.println("Buscar: ");
        valorBuscado = sc.nextInt();

        for (int i = 0; i < array.length; i++) {
            if (valorBuscado == array[i]) {
                System.out.println("El numero es: " + valorBuscado + " en el indice: " + i);
                encontrado = true;
            }
        }
        if (!encontrado) {
            System.out.println("No existe dentro del array!");
        }
    }
}

//"Llegeix 8 enters en un array de 8 caselles. Després llegeix un altre enter: el valor que vols cercar. Mostra l'índex de la primera coincidència. Si no hi és, mostra No trobat. No ordenis ni modifiquis l'array."