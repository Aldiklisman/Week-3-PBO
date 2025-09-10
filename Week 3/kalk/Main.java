import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Masukkan angka pertama: ");
        int angka1 = scanner.nextInt();
        System.out.print("Masukkan angka kedua: ");
        int angka2 = scanner.nextInt();
        System.out.print("Pilih operasi (1 untuk tambah, 2 untuk kali): ");
        int pilihan = scanner.nextInt();
        Kalkulator kalkulator = new Kalkulator(angka1, angka2);
        if (pilihan == 1) {
            System.out.println("Hasil penjumlahan: " + kalkulator.tambah());
        } else if (pilihan == 2) {
            System.out.println("Hasil perkalian: " + kalkulator.kali());
        } else {
            System.out.println("Pilihan tidak valid");
        }
        scanner.close();
    }
}