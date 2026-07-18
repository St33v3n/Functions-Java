import java.util.Scanner;

/**
 * @author Steeven Alexander Calero Celi
 */
public class Ejercicio8 {

    public static double calcularArea(double base, double altura) {
        double area;

        area = base * altura;
        return area;
    }

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        double base;
        double altura;
        double resultado;

        System.out.print("Ingrese la base del rectángulo: ");
        base = entrada.nextDouble();
        System.out.print("Ingrese la altura del rectángulo: ");
        altura = entrada.nextDouble();

        resultado = calcularArea(base, altura);
        System.out.println("El área del rectángulo es: " + resultado);

        entrada.close();
    }
}
