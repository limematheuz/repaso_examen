package arrays2D;

import java.util.Scanner;

public class matriz_01 {
    void main() {
        Scanner sc = new Scanner(System.in);

        int[][] matriz = new int[3][4];

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.println("Rellena la matriz: ");
                matriz[i][j] = sc.nextInt();
            }
        }

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }

        int suma = 0;

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                suma = suma + matriz[i][j];
            }
        }
        System.out.println("suma de todos los elementos: " + suma);
    }
}

//Crear y llenar: declara una matriz de 3 filas y 4 columnas (int[][] matriz = new int[3][4];) y llénala pidiendo los números con Scanner usando dos for anidados.
//Imprimir como tabla: recórrela con otros dos for anidados:
//Dentro del for de columnas (j): usa System.out.print(matriz[i][j] + " ");
//Justo al cerrar el for de columnas (pero dentro del for de filas i): haz un System.out.println(); para saltar de fila.
//Suma total: calcula y muestra la suma de todos los elementos de la matriz.
