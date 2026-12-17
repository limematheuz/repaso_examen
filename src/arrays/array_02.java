package arrays;

import java.util.Scanner;

public class array_02 {
    void main() {
        Scanner sc = new Scanner(System.in);

//        int[] array = new int[6];
//
//        for (int i = 0; i < array.length; i++) {
//            System.out.println("Introduce un numero: ");
//            array[i] = sc.nextInt();
//        }
//
//        for (int i = 0; i < array.length; i++) {
//            System.out.print("[" + array[i] + "]");
//        }
//        System.out.println("\n");
//        for (int i = array.length - 1; i >= 0; i--) {
//            System.out.print("[" + array[i] + "]");
//        }
//
//        System.out.println("\n");
//        for (int i = 0; i < array.length; i++) {
//            System.out.print("[" + array[i] + "]");
//        }

        int[] array = new int[6];

        for (int i = 0; i <array.length ; i++) {
            System.out.println("Introduce un numero: ");
            array[i] = sc.nextInt();
        }

        for (int i = 0; i < array.length; i++) {
            System.out.print("\n" + "normal: " +  array[i]);
        }
        System.out.println("\n");
        for (int j = array.length -1;  j >= 0; j --){
            System.out.print("reves: " +  array[j]);
        }
        System.out.println("\n");
        for (int i = 0; i < array.length; i ++){
            System.out.print("normal: " + array[i]);
        }
    }
}

//Llegeix 6 enters i desa'ls en un array de 6 caselles. Mostra'ls des de l'última casella fins a la primera. Després torna'ls a mostrar en l'ordre original per comprovar que el contingut no ha canviat. Utilitza un únic array.