package arrays;

import java.util.Scanner;

public class array_05 {
    void main(){
        Scanner sc = new Scanner(System.in);
//
//        int[] array = new int[7];
//
//        for (int i = 0; i < array.length; i ++){
//            System.out.println("Introduce un numero: ");
//            array[i] = sc.nextInt();
//        }
//
//        int max = array[0];
//        int min = array[0];
//        int posMax = 0;
//        int posMin = 0;
//
//        for (int i = 0; i < array.length; i ++){
//            if (array[i] > max){
//                max = array[i];
//                posMax = i;
//            }
//            if (array[i] < min){
//                min = array[i];
//                posMin = i;
//            }
//
//        }
//
//        System.out.println("Maximo: " + max + " en la posicion: " + posMax);
//        System.out.println("Minimo: " + min + " en la posicion: " + posMin);

        int[] array = new int[7];

        for (int i = 0; i < array.length; i++){
            System.out.println("Introduce un numero: ");
            array[i] = sc.nextInt();
        }

        int max = array[0];
        int min = array[0];
        int posMin = 0;
        int posMax = 0;

        for (int i = 0; i < array.length; i ++){
            if (array[i] > max){
                max = array[i];
                posMax = i;
            }
            if(array[i] < min){
                min = array[i];
                posMin = i;
            }
        }
        System.out.println("El valor maximo: " + max + " en la posicion: " + posMax);
        System.out.println("El valor minimo: " + min + " en la posicion: " + posMin);

    }

}

//"Llegeix 7 enters i desa'ls en un array de 7 caselles. Troba el valor màxim i el mínim, i mostra també l'índex de cadascun. Si un extrem apareix diverses vegades, mostra la primera posició on apareix."