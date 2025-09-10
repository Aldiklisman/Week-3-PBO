package Grade;

import java.util.Scanner;

public class Nilai {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Masukkan nilai (0-100): ");
        int nilai = scanner.nextInt();

        if (nilai >= 0 && nilai <= 100) {
            if (nilai >= 65) {
                System.out.println("Selamat, Anda lulus!");
                } else {
                System.out.println("Maaf, Anda tidak lulus.");
                }
                if (nilai >= 85) {
                    System.out.println("Nilai Anda: A");
                } else if (nilai >= 70) {
                    System.out.println("Nilai Anda: B");
                } else if (nilai >= 55) {
                    System.out.println("Nilai Anda: C");
                } else if (nilai >= 40) {
                    System.out.println("Nilai Anda: D");
                } else {
                    System.out.println("Nilai Anda: E");
                }
        } else {
            System.out.println("Nilai yang dimasukkan tidak valid. Harus antara 0-100.");
        }

        scanner.close();
    }    
}
