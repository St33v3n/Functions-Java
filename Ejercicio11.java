import java.util.Scanner;

/**
 * @author Steeven Alexander Calero Celi
 */
public class Ejercicio11 {

    public static boolean esPar(int numero) {
        boolean resultado;

        resultado = numero % 2 == 0;

        return resultado;
    }

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int numero;
        boolean resultado;

        do {
            System.out.print("Ingrese un número entero positivo: ");
            numero = entrada.nextInt();

            if (numero < 0) {
                System.out.println(
                    "El número no puede ser negativo. Inténtelo nuevamente."
                );
            }

        } while (numero < 0);

        resultado = esPar(numero);

        if (resultado) {
            System.out.println("El número " + numero + " es par.");
        } else {
            System.out.println("El número " + numero + " es impar.");
        }

        entrada.close();
    }
}
