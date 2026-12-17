package examen;

public class CalcularNotas {
    public static double calcularMedia(double nota1, double nota2, double nota3){
        return (nota1 + nota2 + nota3)/ 3;
    }

    void main(){
        double calculoMedia = calcularMedia(7.5, 8.0, 6.5);

        if (calculoMedia >= 5){
            System.out.println("APROBADO");
        }else {
            System.out.println("SUSPENSO");
        }

        System.out.println("La media es: " + calculoMedia);
    }

}
