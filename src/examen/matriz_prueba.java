package examen;

public class matriz_prueba {

    public static String saluda(String nombre) {
        return nombre = "Hola" + nombre;
    }

    void main() {
        int contador = 0;

        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 2; j++) {
                contador++;
            }
        }

        String hey = saluda("Matheus");
        System.out.println(hey);
        System.out.println(contador);
    }
}
