import java.util.Scanner;

public class RegistroTemperaturas {

    // Procedimiento para mostrar todas las temperaturas
    public static void mostrarTemperaturas(double[] temperaturas) {
        System.out.println("\nTemperaturas registradas:");
        String[] dias = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"};
        for (int i = 0; i < temperaturas.length; i++) {
            System.out.println(dias[i] + ": " + temperaturas[i] + "°C");
        }
    }

    // Función para obtener la temperatura máxima
    public static double obtenerMaxima(double[] temperaturas) {
        double max = temperaturas[0];
        for (int i = 1; i < temperaturas.length; i++) {
            if (temperaturas[i] > max) {
                max = temperaturas[i];
            }
        }
        return max;
    }

    // Método sobrecargado: mostrar máxima sin día
    public static void mostrarMaxima(double temperatura) {
        System.out.println("La temperatura máxima registrada es: " + temperatura + "°C");
    }

    // Método sobrecargado: mostrar máxima con día
    public static void mostrarMaxima(double temperatura, String dia) {
        System.out.println("La temperatura máxima fue de " + temperatura + "°C el día " + dia);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] temperaturas = new double[7];
        String[] dias = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"};
        boolean salir = false;

        while (!salir) {
            System.out.println("\n--- MENÚ ---");
            System.out.println("1. Ingresar temperaturas");
            System.out.println("2. Mostrar todas las temperaturas");
            System.out.println("3. Mostrar temperatura máxima");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");
            int opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    for (int i = 0; i < temperaturas.length; i++) {
                        System.out.print("Ingrese la temperatura del " + dias[i] + ": ");
                        temperaturas[i] = scanner.nextDouble();
                    }
                    break;

                case 2:
                    mostrarTemperaturas(temperaturas);
                    break;

                case 3:
                    double maxima = obtenerMaxima(temperaturas);
                    int indiceMax = 0;
                    for (int i = 0; i < temperaturas.length; i++) {
                        if (temperaturas[i] == maxima) {
                            indiceMax = i;
                            break;
                        }
                    }
                    mostrarMaxima(maxima);
                    mostrarMaxima(maxima, dias[indiceMax]);
                    break;

                case 4:
                    salir = true;
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opción inválida. Intente de nuevo.");
            }
        }

        scanner.close();
    }
}
