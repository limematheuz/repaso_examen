package arrays;

import java.util.Scanner;

public class array_08 {
    void main() {
        Scanner sc = new Scanner(System.in);

        int[] arrayInicial = {10, 20, 30, 40, 50};

        System.out.println("Introduce un index: ");
        int index = sc.nextInt();

        while (index < 0 || index >= arrayInicial.length) {
            System.out.println("Index no valido!");

            System.out.println("\nVuelve a probar: ");
            index = sc.nextInt();
        }

        System.out.println("Introduce el valor del index: ");
        arrayInicial[index] = sc.nextInt();

        for (int i = 0; i < arrayInicial.length; i++) {
            System.out.println(arrayInicial[i]);
        }

    }
}

//"Llegeix 5 enters en un array de 5 caselles. Demana l'índex de la casella que es vol modificar. Si és menor que 0 o més gran o igual que la longitud, mostra Índex no vàlid i torna a demanar-lo fins que sigui correcte. Només llavors demana el nou valor, modifica aquella casella i mostra l'array complet."