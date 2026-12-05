/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan4;

import java.util.Scanner;

/**
 *
 * @author LULUK
 */
public class Atm {
    private nasabah[] databaseNasabah; // Menyimpan kumpulan semua nasabah

    // Konstruktor ATM menerima daftar seluruh nasabah
    public Atm(nasabah[] databaseNasabah) {
        this.databaseNasabah = databaseNasabah;
    }

    public void mulai() {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== SELAMAT DATANG DI MESIN ATM ===");
        
        // 1. User diminta menginput nama bank
        System.out.print("Masukkan Nama Bank (Contoh: BCA / Mandiri): ");
        String inputBank = scanner.nextLine();

        // Cari nasabah dan rekening yang cocok di seluruh database
        nasabah nasabahAktif = null;
        Rekening rekeningTerkait = null;

        for (int i = 0; i < databaseNasabah.length; i++) {
            // Cek apakah nasabah ke-i punya rekening di bank tersebut
            Rekening rek = databaseNasabah[i].cariRekeningBerdasarkanBank(inputBank);
            if (rek != null) {
                nasabahAktif = databaseNasabah[i];
                rekeningTerkait = rek;
                break; // Ketemu, hentikan pencarian
            }
        }

        // Kalau setelah dicek semua tidak ada yang cocok
        if (nasabahAktif == null) {
            System.out.println("Maaf, rekening dengan bank " + inputBank + " tidak ditemukan di sistem!");
            return; // Keluar dari program
        }

        System.out.println("-> Rekening ditemukan atas nama: " + nasabahAktif.getNama());

        // 2. User diminta menginput PIN milik nasabah tersebut
        int kesempatan = 3;
        boolean isLogin = false;

        while (kesempatan > 0) {
            System.out.print("Masukkan PIN Anda: ");
            String inputPin = scanner.nextLine();

            if (nasabahAktif.verifikasiPin(inputPin)) {
                System.out.println("Login Berhasil! Halo, " + nasabahAktif.getNama());
                isLogin = true;
                break;
            } else {
                kesempatan--;
                System.out.println("PIN Salah! Sisa kesempatan: " + kesempatan);
                if (kesempatan == 0) {
                    System.out.println("\n[PERINGATAN] PIN salah 3 kali. Kartu Anda diblokir!");
                    System.exit(0); // End eksekusi
                }
            }
        }

        // 3. Masuk ke Menu Transaksi
        if (isLogin) {
            int pilihan = 0;
            do {
                System.out.println("\n===========================");
                System.out.println("    MENU ATM BANK " + inputBank.toUpperCase());
                System.out.println("    No Rek: " + rekeningTerkait.getNomorRekening());
                System.out.println("===========================");
                System.out.println("1. Cek Saldo");
                System.out.println("2. Tarik Tunai");
                System.out.println("3. Setor Tunai");
                System.out.println("4. Keluar");
                System.out.print("Pilih menu (1-4): ");
                pilihan = scanner.nextInt();

                switch (pilihan) {
                    case 1:
                        System.out.println("Saldo Anda saat ini: Rp " + rekeningTerkait.getSaldo());
                        break;
                    case 2:
                        System.out.print("Masukkan jumlah penarikan: Rp ");
                        double jumlahTarik = scanner.nextDouble();
                        rekeningTerkait.tarik(jumlahTarik);
                        break;
                    case 3:
                        System.out.print("Masukkan jumlah setor: Rp ");
                        double jumlahSetor = scanner.nextDouble();
                        rekeningTerkait.setor(jumlahSetor);
                        break;
                    case 4:
                        System.out.println("Terima kasih telah menggunakan ATM ini.");
                        break;
                    default:
                        System.out.println("Pilihan tidak valid!");
                }
            } while (pilihan != 4);
        }
        scanner.close();
    }
    
}
