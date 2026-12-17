package examen;

import java.util.Scanner;

public class Calculadora {

    Scanner sc = new Scanner(System.in);

    public static double calcularDescuento(double precio, double descuento) {

        double calculoDes = precio * (descuento / 100);

        double precioFinal = precio - calculoDes;

        return precioFinal;

    }

    void main() {
        double resultado = calcularDescuento(120.0, 25.0);

        System.out.println(resultado);

    }

}


//Vamos a cambiar completamente el ejercicio anterior.
//
//Crea una clase llamada Calculadora que tenga un método llamado:
//public static double calcularDescuento(double precio, double descuento)
//
//
//El método debe:
//1. Recibir el precio original de un producto.
//2. Recibir el porcentaje de descuento.
//3. Calcular cuánto dinero se descuenta.
//4. Devolver el precio final utilizando return.
//En el main, utiliza:
//        - Precio: 120.0
//        - Descuento: 25.0
//Llama al método e imprime el precio final.
//
//Pista: para calcular el precio final tendrás que restar al precio original el importe del descuento.