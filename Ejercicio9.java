import java.util.Scanner;

/**
 * @author Steeven Alexander Calero Celi
 */
public class Ejercicio9 {

    public static double calcularPromedio(double n1, double n2, double n3) {
        double promedio;

        promedio = (n1 + n2 + n3) / 3;
        return promedio;
    }

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        double nota1;
        double nota2;
        double nota3;
        double promedioFinal;

        System.out.print("Ingrese la primera nota: ");
        nota1 = entrada.nextDouble();
        System.out.print("Ingrese la segunda nota: ");
        nota2 = entrada.nextDouble();
        System.out.print("Ingrese la tercera nota: ");
        nota3 = entrada.nextDouble();

        promedioFinal = calcularPromedio(nota1, nota2, nota3);
        System.out.printf("Promedio final: %.2f%n", promedioFinal);

        if (promedioFinal >= 7) {
            System.out.println("El estudiante aprobó.");
        } else {
            System.out.println("El estudiante no aprobó.");
        }

        entrada.close();
    }
}
