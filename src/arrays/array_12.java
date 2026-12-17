package arrays;

import java.util.Scanner;

public class array_12 {
    void main() {
        Scanner sc = new Scanner(System.in);

        String[] alumnos = {"Maria", "Jose", "Pepito", "Carlos", "Andres", "Matheus", "Nuria", "Bia", "Julia", "Clara"};
        int[] notas = new int[alumnos.length];

        for (int i = 0; i < alumnos.length; i++) {
            System.out.println("Introduce la nota de " + alumnos[i] + ": ");
            int nota = sc.nextInt();

            while (nota < 0 || nota > 10) {
                System.out.println("Nota no valida!");
                System.out.println();
                System.out.println("Vuelve a introducir la nota de " + alumnos[i] + ": ");
                nota = sc.nextInt();
            }
            notas[i] = nota;
        }

        for (int i = 0; i < alumnos.length; i++) {
            System.out.print("| " + alumnos[i] + " |");
        }
        for (int i = 0; i < notas.length; i++) {
            System.out.print("| " + notas[i] + " |");

        }

        double suma = 0;

        for (int i = 0; i < notas.length; i++) {
            suma = suma + notas[i];
        }

        int aprobados = 0;
        int suspensos = 0;

        double mediana = suma / notas.length;
        System.out.println("La mediana del grupo es: " + mediana);

        for (int i = 0; i < notas.length; i++) {
            if (notas[i] >= 5) {
                System.out.println(alumnos[i] + " Esta aprovado!");
                aprobados++;
            } else {
                System.out.println(alumnos[i] + " Esta suspendido!");
                suspensos++;
            }
        }

        int max = notas[0];
        int min = notas[0];

        for (int i = 0; i < notas.length; i++) {
            if (notas[i] > max) {
                max = notas[i];
            }
            if (notas[i] < min) {
                min = notas[i];
            }
        }

        boolean alguienSupera = false;

        for (int i = 0; i < notas.length; i++) {
            if (notas[i] > mediana) {
                System.out.println("SObre la mediana" + alumnos[i] + " En el index: " + i);
                alguienSupera = true;
            }
        }

        if (!alguienSupera){
            System.out.println("Ninguna nota supera la mediana!");
        }
        System.out.println("El total de aprobados: " + aprobados);
        System.out.println("El total de suspendidos: " + suspensos);
        System.out.println("La nota maxima es: " + max);
        System.out.println("La nota minima es: " + min);
    }
}

//"Llegeix les notes enteres de 10 alumnes i desa-les en un array de 10 caselles. Cada nota ha d'estar entre 0 i 10, inclosos. Si una nota és fora de rang, mostra Nota no vàlida i repeteix la lectura per al mateix alumne. Una nota rebutjada no ha d'ocupar cap casella ni fer avançar a l'alumne següent.
//
//Quan s'hagin desat les 10 notes vàlides, recorre l'array i mostra:
//
//La mitjana del grup amb decimals.
//El nombre d'aprovats (nota ≥ 5) i de suspesos.
//La nota màxima i la mínima.
//Els índexs dels alumnes amb nota estrictament superior a la mitjana. Si no n'hi ha cap, mostra Cap nota supera la mitjana."