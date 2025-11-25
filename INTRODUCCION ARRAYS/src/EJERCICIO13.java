import java.util.Scanner;

public class EJERCICIO13 {

    public static int[] leerEnteros() {

        Scanner sc = new Scanner(System.in);
        System.out.println("¿Cuántos números quieres introducir?");
        int cantidad = sc.nextInt();

        int[] numeros = new int[cantidad];
        System.out.println("Introduce los números:");

        int posicion = 0;
        while (posicion < cantidad) {
            numeros[posicion] = sc.nextInt();
            posicion = posicion + 1;
        }
        return numeros;
    }

    public static void imprimir(int[] array) {
        int posicion = 0;
        while (posicion < array.length) {
            System.out.print(array[posicion] + " ");
            posicion = posicion + 1;
        }
        System.out.println();
    }


    public static void main(String[] args) {

        int[] numeros = leerEnteros();
        System.out.println("Array original:");
        imprimir(numeros);

    }
}
