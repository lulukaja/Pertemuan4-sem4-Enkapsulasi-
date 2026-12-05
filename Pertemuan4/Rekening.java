/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan4;

/**
 *
 * @author LULUK
 */
public class Rekening {
   private String nomorRekening;
    private double saldo;

    public Rekening(String nomorRekening, double saldoAwal) {
        this.nomorRekening = nomorRekening;
        if (saldoAwal >= 0) {
            this.saldo = saldoAwal;
        } else {
            this.saldo = 0;
        }
    }

    public String getNomorRekening() {
        return nomorRekening;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setor(double jumlah) {
        if (jumlah > 0) {
            saldo += jumlah;
            System.out.println("Setor tunai berhasil! Saldo sekarang: " + saldo);
        } else {
            System.out.println("Nominal setor tidak VALID!");
        }
    }

    public void tarik(double jumlah) {
        if (jumlah > 0) {
            if (saldo >= jumlah) {
                saldo -= jumlah;
                System.out.println("Tarik tunai berhasil! Sisa saldo: " + saldo);
            } else {
                System.out.println("Gagal! Saldo tidak mencukupi.");
            }
        } else {
            System.out.println("Nominal penarikan tidak VALID!");
        }
    }
}
