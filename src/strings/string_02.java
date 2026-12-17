package strings;

import java.util.Locale;
import java.util.Scanner;

public class string_02 {
    void main(){
        Scanner sc = new Scanner(System.in);

        System.out.println("Escribe una frase: ");
        String frase = sc.nextLine();

        String fraseConvertida = frase.toLowerCase(Locale.ROOT);

        int contador = 0;

        for (int i = 0; i < fraseConvertida.length(); i ++){
            if (fraseConvertida.charAt(i) == ('a') || fraseConvertida.charAt(i) == ('e') || fraseConvertida.charAt(i) == ('i') || fraseConvertida.charAt(i) == ('o') || fraseConvertida.charAt(i) == ('u')){
                contador++;
            }
        }
        System.out.println(contador);
    }
}

//Pide una frase por teclado (sc.nextLine()).
//Cuenta cuántas vocales tiene en total (a, e, i, o, u, contando tanto mayúsculas como minúsculas).
//Muestra el total al final.
//Pistas para pensarlo (sin código):
//Truco para no escribir el doble de if: antes del for, convierte la frase a minúsculas con .toLowerCase() (ojo: los Strings son inmutables, así que debes guardar el resultado en la variable: frase = frase.toLowerCase();).
//Comparar letras (char): una letra sacada con charAt(i) se compara con == y va entre comillas simples ('a', 'e', 'i', 'o', 'u'), no comillas dobles.