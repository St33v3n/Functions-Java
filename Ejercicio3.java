import java.util.Scanner;

/**
 * @author Steeven Alexander Calero Celi
 */
public class Ejercicio3 {

    public static void saludar(String nombre) {
        System.out.println("Bienvenido " + nombre + ".");
    }

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        String nombre;

        System.out.print("Ingrese su nombre: ");
        nombre = entrada.nextLine();
        saludar(nombre);

        entrada.close();
    }
}