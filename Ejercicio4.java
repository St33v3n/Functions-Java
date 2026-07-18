import java.util.Scanner;

/**
 * @author Steeven Alexander Calero Celi
 */
public class Ejercicio4 {

    public static void mostrarDatos(String nombre, int edad) {
        System.out.println("\n--- DATOS DE LA PERSONA ---");
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad + " años");

        if (edad >= 18) {
            System.out.println("La persona es mayor de edad.");
        } else {
            System.out.println("La persona es menor de edad.");
        }
    }

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        String nombre;
        int edad;

        System.out.print("Ingrese su nombre: ");
        nombre = entrada.nextLine();
        System.out.print("Ingrese su edad: ");
        edad = entrada.nextInt();

        mostrarDatos(nombre, edad);
        entrada.close();
    }
}
