package examen;

import java.util.ArrayList;

public class gestion_nombres {
    void main() {
        ArrayList<String> nombres = new ArrayList<>();
        nombres.add("Laura");
        nombres.add("Carlos");
        nombres.add("Ana");
        nombres.add("Pedro");


        int contador = 0;

//        for (int i = 0; i < nombres.size(); i++) {
//            if (nombres.get(i).length() > 4) {
//                System.out.println(nombres.get(i));
//                contador++;
//            }
//        }

        for (String nombre : nombres){
            if (nombre.length() > 4) {
                System.out.println(nombre);
                contador++;
            }
        }
        if (contador == 0) {
            System.out.println("No tiene mas de 4 caracteres");

        }
        System.out.println(contador);

        System.out.println("Esta lista contiene: " + nombres.size() + " nombres");
    }
}

//Crea un programa que trabaje con un ArrayList<String>.
//
//Debe realizar lo siguiente:
//        1. Crear una lista vacía de nombres.
//        2. Añadir estos nombres: "Laura", "Carlos", "Ana", "Pedro".
//        3. Recorrer la lista con un bucle for.
//        4. Mostrar únicamente los nombres que tengan más de 4 caracteres.
//5. Mostrar al final cuántos nombres contiene la lista.
//        Pista: puedes utilizar length() para conocer la longitud de un String y size() para conocer el tamaño de un ArrayList.