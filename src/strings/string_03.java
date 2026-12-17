package strings;

import java.util.Scanner;

public class string_03 {
    void main(){
        Scanner sc = new Scanner(System.in);

        System.out.println("Escribe tu correo: ");
        String email = sc.nextLine();

        int posArroba = email.indexOf("@");
        String dominio = email.substring(posArroba + 1);

        if (posArroba == -1){
            System.out.println("Correo no valido!");
        }else{
            System.out.println(email.substring(0, posArroba));
            System.out.println(dominio);
        }

        if (dominio.equals("lasalle.cat")){
            System.out.println("El correo es de la salle!");
        }else{
            System.out.println("no es de la salle");
        }
    }
}

//email.equals("")
//Pide un correo electrónico por teclado (ej. "matheus@lasalle.cat").
//Busca la posición de "@" con indexOf("@").
//Si devuelve -1, muestra "Correo no válido".
//Si sí tiene @:
//Saca con substring el usuario (desde 0 hasta la @) y muéstralo.
//Saca con substring el dominio (desde justo después de la @ hasta el final) y muéstralo.
//Comprueba con .equals() si el dominio es "lasalle.cat" y muestra si es correo de La Salle o no.