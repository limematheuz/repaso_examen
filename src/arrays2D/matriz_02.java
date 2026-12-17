package arrays2D;

import java.util.Scanner;

public class matriz_02 {
    void main() {
        Scanner sc = new Scanner(System.in);

        int[][] matriz = {{1, 2, 3, 4}, {5, 6, 7, 8}, {9, 10, 11, 12}};



        for (int i = 0; i < matriz.length; i ++){
            int suma = 0;
            for (int j = 0; j < matriz[i].length; j++){
                suma = suma + matriz[i][j];
            }
            System.out.println(suma);
        }
    }
}

//Usa esta matriz ya rellena para probar rápido: int[][] matriz = { {1, 2, 3, 4}, {5, 6, 7, 8}, {9, 10, 11, 12} };
//
//Reto — Parte A: Suma de cada fila
//
//Queremos que imprima el total de cada fila por separado:
//
//Fila 0: 10
//Fila 1: 26
//Fila 2: 42
//Piénsalo en 2 preguntas:
//En matriz_01 sumaste toda la matriz poniendo int suma = 0; antes de los dos for.
//        ¿Dónde tienes que poner int sumaFila = 0; ahora para que se reinicie a 0 al empezar cada fila nueva?
//        ¿Dónde imprimes sumaFila para que salga una vez por cada fila (al acabar sus columnas)?
//
//Inténtalo en matriz_02 y pégame el código cuando lo tengas.
