package strings;

import java.util.Scanner;

public class string_01 {
    void main(){
        Scanner sc = new Scanner(System.in);

        System.out.println("Esscribe una palabra: ");
        String frase = sc.nextLine();

        System.out.println(frase.length());
        System.out.println(frase.charAt(0));
        System.out.println(frase.charAt(frase.length() -1));

        for (int i = 0; i <frase.length() ; i++) {
            System.out.println(i + ": " + frase.charAt(i));
        }
    }
}

//Pide una palabra o frase por teclado (sc.nextLine()).
//Muestra:
//Su longitud
//La primera letra
//La última letra
//Recórrela con un for y muestra cada índice junto con su letra (ej. 0: H, 1: o, 2: l, 3: a).