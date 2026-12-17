package examen;

import java.util.ArrayList;

public class arrayList_gepeto {
    void main(){
        ArrayList<String> productos = new ArrayList<>();

        productos.add("Ordeador");
        productos.add("Raton");
        productos.add("Teclado");
        productos.add("Pantalla");
        productos.add("USB");

        productos.remove(1);

        for (int i = 0; i < productos.size(); i++) {
            if (productos.get(i).length() > 6){
                System.out.println(productos.get(i));
            }else {
                System.out.println("Menos de 6 " + productos.get(i));
            }
        }

    }


}
