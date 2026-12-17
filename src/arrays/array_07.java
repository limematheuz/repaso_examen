package arrays;

import java.util.Scanner;

public class array_07 {
    void main() {
        Scanner sc = new Scanner(System.in);

        int[] array = new int[8];

        for (int i = 0; i < array.length; i++) {
            System.out.println("Introduce un numero: ");
            array[i] = sc.nextInt();
        }

        int contador = 0;
        int valorBuscado = 0;

        System.out.println("Numero a buscar: ");
        valorBuscado = sc.nextInt();

        for (int i = 0; i < array.length; i++) {
            if (valorBuscado == array[i]) {
                contador++;
                System.out.println("encontrado en las posiciones: " + i);
            }
        }
        if (contador == 0) {
            System.out.println("No se ha encontrado nada!");
        }
    }
}

//"Llegeix 8 enters en un array de 8 caselles i, després, un valor que vols comptar. Mostra tots els índexs on apareix i el nombre total d'aparicions. Si no apareix, mostra un total de 0 i el missatge Cap coincidència. No cal guardar els índexs en un altre array."