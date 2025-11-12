import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("¿Cuántas calificaciones deseas ingresar? ");
        int n = scanner.nextInt();
        scanner.nextLine(); // limpiar buffer

        int[] calificaciones = new int[n];
        System.out.println("Ingresa las " + n + " calificaciones separadas por espacios o comas:");
        String linea = scanner.nextLine();

        linea = linea.replace(",", " ");
        String[] partes = linea.trim().split("\\s+");

        if (partes.length != n) {
            System.out.println(" Error: ingresaste " + partes.length + " calificaciones en lugar de " + n);
            scanner.close();
            return;
        }

        for (int i = 0; i < n; i++) {
            calificaciones[i] = Integer.parseInt(partes[i]);
        }

        BubbleSort sorting = new BubbleSort();
        sorting.sort(calificaciones);

        System.out.println("\n Calificaciones ordenadas de menor a mayor:");
        for (int calificacion : calificaciones) {
            System.out.print(calificacion + " ");
        }

        scanner.close();
    }
}
