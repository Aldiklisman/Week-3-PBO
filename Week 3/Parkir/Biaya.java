package Parkir;

import java.util.Scanner;

public class Biaya {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final int BIAYA_MOBIL = 5000;
        final int BIAYA_MOTOR = 2000;
        int totalBiaya = 0;

        System.out.println("Program Perhitungan Biaya Parkir Selama 1 Minggu (7 Hari)");
        System.out.print("Masukkan jumlah hari masuk (maksimal 7 hari): ");
        int jumlahHari = scanner.nextInt();

        if (jumlahHari < 1 || jumlahHari > 7) {
            System.out.println("Jumlah hari harus antara 1 hingga 7.");
            return;
        }

        for (int i = 1; i <= jumlahHari; i++) {
            System.out.print("Masukkan jenis kendaraan untuk hari ke-" + i + " (mobil/motor): ");
            String jenisKendaraan = scanner.next().toLowerCase();

            if (jenisKendaraan.equals("mobil")) {
                totalBiaya += BIAYA_MOBIL;
            } else if (jenisKendaraan.equals("motor")) {
                totalBiaya += BIAYA_MOTOR;
            } else {
                System.out.println("Jenis kendaraan tidak valid. Hanya 'mobil' atau 'motor' yang diperbolehkan.");
                i--; 
            }
        }

        System.out.println("Total biaya parkir untuk " + jumlahHari + " hari adalah: Rp" + totalBiaya);
        scanner.close();
    }
}