package arrays;

import java.util.Scanner;

public class array_04 {
    void main(){
        Scanner sc = new Scanner(System.in);

//        int[] array = new int[4];
//
//        for (int i = 0; i < array.length; i++ ){
//            System.out.println("Introduce un numero: ");
//            array[i] = sc.nextInt();
//        }
//
//        int negativos = 0;
//        int positivos = 0;
//        int zero = 0;
//
//        for (int i = 0; i < array.length; i++){
//            if (array[i] < 0){
//                negativos++;
//            } else if (array[i] > 0) {
//                positivos++;
//            } else if (array[i] == 0) {
//                zero++;
//            }
//        }
//
//        System.out.println(negativos);
//        System.out.println(positivos);
//        System.out.println(zero);

        int[] array = new int[8];

        for (int i = 0; i < array.length; i ++){
            System.out.println("Introduce un numero: ");
            array[i] = sc.nextInt();
        }

        int positivos = 0;
        int negativos = 0;
        int ceros = 0;

        for (int i = 0; i < array.length; i ++){
            if (array[i] > 0){
                positivos++;
            }else if(array[i] < 0){
                negativos++;
            } else if (array[i] == 0) {
                ceros++;
            }
        }

        for (int i = 0; i < array.length; i ++){
            System.out.println(array[i]);
        }

        System.out.println("positivos: " + positivos);
        System.out.println("negativos: " + negativos);
        System.out.println("ceros: " + ceros);

    }

}

//"Llegeix 8 enters i desa'ls en un array de 8 caselles. En un recorregut posterior, compta quants són positius, quants són negatius i quants són zero. Mostra els tres recomptes."