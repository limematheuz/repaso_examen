package arrays;

import java.util.Scanner;

public class array_03 {
    void main(){
        Scanner sc = new Scanner(System.in);

//        int[] array = new int[5];
//        double suma = 0;
//
//        for (int i = 0; i < array.length; i++){
//            System.out.println("Introduce un numero: ");
//            array[i] = sc.nextInt();
//            suma = suma + array[i];
////            0 = 0 + 2;
////            2 = 2 + 4;
////            6 = 6 + 5;
////            11 = 11 + 7;
////            18 = 18 + 10;
//        }
//        double media = suma/ array.length;
//
//        System.out.println(suma);
//        System.out.println(media);

        int[] array = new int[5];

        for(int i = 0; i < array.length; i ++){
            System.out.println("Introduce un numero: ");
            array[i] = sc.nextInt();
        }

        double suma = 0;
        double media = 0;

        for (int i = 0; i < array.length; i++) {
            suma = suma + array[i];
        }

        media = suma/ array.length;

        System.out.println("la suma total: " + suma);

        System.out.println("el array tiene: " + array.length + " posiciones");

        System.out.println("La media es: " + media);
    }
}

//Llegeix 5 enters i desa'ls en un array de 5 caselles. Després, recorre l'array per calcular la suma i la mitjana aritmètica. La mitjana ha de conservar els decimals."