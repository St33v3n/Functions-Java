import java.util.Scanner;

/**
 * @author Steeven Alexander Calero Celi
 */
public class Ejercicio10 {

    public static int mayor(int a, int b) {
        int numeroMayor;

        if (a >= b) {
            numeroMayor = a;
        } else {
            numeroMayor = b;
        }
        return numeroMayor;
    }

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int numero1;
        int numero2;
        int resultado;

        System.out.print("Ingrese el primer número: ");
        numero1 = entrada.nextInt();
        System.out.print("Ingrese el segundo número: ");
        numero2 = entrada.nextInt();

        resultado = mayor(numero1, numero2);

        if (numero1 == numero2) {
            System.out.println("Los dos números son iguales.");
        } else {
            System.out.println("El número mayor es: " + resultado);
        }

        entrada.close();
    }
}
