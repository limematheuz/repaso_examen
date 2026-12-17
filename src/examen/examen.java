package examen;

public class examen {
    public static class temps {

        public static int diasCalorosos(double[] temps, double llindar) {
            int dias = 0;
            for (int i = 0; i < temps.length; i++){
                if (temps[i] > llindar){
                    dias ++;
                }
            }
            return dias;
        }

        void main() {
            double[] temps = {18.5, 24.0, 31.2, 27.8, 15.0, 33.1, 29.4};

            int dias = diasCalorosos(temps, 20);
            System.out.println(dias);

            double max = temps[0];

            for (int i = 0; i < temps.length; i++){
                if (temps[i] > max){
                    max = temps[i];
                }
            }
            System.out.println(max);
        }
    }
}
