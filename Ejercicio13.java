import java.util.Scanner;

public class Ejercicio13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numeros = new int[10];
        int contador = 0;

        for (int i = 0; i < 10; i++) {
            System.out.print("Ingrese el numero " + (i + 1) + ": ");
            numeros[i] = sc.nextInt();
        }

        System.out.print("Ingrese el numero que desea contar: ");
        int buscar = sc.nextInt();

        for (int i = 0; i < 10; i++) {
            if (numeros[i] == buscar) {
                contador++;
            }
        }

        System.out.println("El numero " + buscar + " aparece " + contador + " veces.");

        sc.close();
    }
}