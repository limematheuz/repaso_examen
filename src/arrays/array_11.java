package arrays;

import java.util.Scanner;

public class array_11 {
    void main() {
        Scanner sc = new Scanner(System.in);

        int[] array = new int[7];

        for (int i = 0; i < array.length; i++) {
            System.out.println("Introduce un numero: ");
            array[i] = sc.nextInt();
        }

        for (int i = 0; i < array.length/ 2; i++){
            int aux = array[i];
            array[i] = array[array.length - 1 - i];
            array[array.length - 1 - i] =  aux;
        }

        for (int i = 0; i < array.length; i ++){
            System.out.print("| " + array[i] + " |");
        }
    }
}



//"Llegeix 7 enters en un array de 7 caselles. Modifica aquest mateix array perquè els valors quedin en l'ordre contrari: el primer passa a ser l'últim, el segon passa a ser el penúltim, etc. Mostra el contingut final recorrent-lo des de l'índex 0 fins a l'últim. Utilitza un únic array i una variable auxiliar per als intercanvis."

