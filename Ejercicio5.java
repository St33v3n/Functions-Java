import java.util.Scanner;

/**
 * @author Steeven Alexander Calero Celi
 */
public class Ejercicio5 {

    public static void operaciones(double a, double b) {
        double suma;
        double resta;
        double multiplicacion;
        double division;

        suma = a + b;
        resta = a - b;
        multiplicacion = a * b;

        System.out.println("\n--- RESULTADOS ---");
        System.out.println("Suma: " + suma);
        System.out.println("Resta: " + resta);
        System.out.println("Multiplicación: " + multiplicacion);

        if (b != 0) {
            division = a / b;
            System.out.println("División: " + division);
        } else {
            System.out.println("División: no es posible dividir para cero.");
        }
    }

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        double numero1;
        double numero2;

        System.out.print("Ingrese el primer número: ");
        numero1 = entrada.nextDouble();
        System.out.print("Ingrese el segundo número: ");
        numero2 = entrada.nextDouble();

        operaciones(numero1, numero2);
        entrada.close();
    }
}
