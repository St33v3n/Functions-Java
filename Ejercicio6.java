import java.util.Random;

/**
 * @author Steeven Alexander Calero Celi
 */
public class Ejercicio6 {

    public static int obtenerNumero() {
        Random aleatorio = new Random();
        int numero;

        numero = aleatorio.nextInt(100) + 1;
        return numero;
    }

    public static void main(String[] args) {
        int numeroRecibido;

        numeroRecibido = obtenerNumero();
        System.out.println("Número aleatorio generado: " + numeroRecibido);
    }
}
