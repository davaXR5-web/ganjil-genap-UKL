import java.util.Scanner;

public class ganjilgenap {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan angka: ");
        if (input.hasNextInt()) {
            int bilangan = input.nextInt();
            if (bilangan % 2 == 0) {
                System.out.println("\nHasil:");
                System.out.println("angka " + bilangan + " adalah bilangan GENAP.");
            } else {
                System.out.println("\nHasil:");
                System.out.println("angka " + bilangan + " adalah bilangan GANJIL.");
            }
        } else {
            System.out.println("\nInput tidak valid. Harap masukkan bilangan bulat.");
        }
        input.close();
    }
}