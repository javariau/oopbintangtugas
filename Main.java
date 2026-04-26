import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Main {
    public static void main(String[] args) {
        // Buat objek rekening
        Tabungan tabungan = new Tabungan("Alice", "123456", 1000000, 5.0);
        Giro giro = new Giro("Bob", "654321", 500000, 200000);
        Deposito deposito = new Deposito("Charlie", "789012", 2000000, 12, 6.0);

        // ArrayList untuk menyimpan rekening
        ArrayList<Rekening> rekeningList = new ArrayList<>();
        rekeningList.add(tabungan);
        rekeningList.add(giro);
        rekeningList.add(deposito);

        // Lakukan transaksi
        System.out.println("=== Transaksi ===");
        tabungan.setor(50000);
        tabungan.setor(100000, true); // Transfer
        tabungan.tarik(20000);
        tabungan.hitungBunga(3);

        giro.setor(100000);
        giro.tarik(300000); // Melebihi saldo tapi dalam limit

        deposito.hitungBunga();
        deposito.tarik(0); // Penarikan sebelum jatuh tempo

        // Tampilkan info semua rekening
        System.out.println("\n=== Informasi Rekening ===");
        for (Rekening rek : rekeningList) {
            rek.tampilkanInfo();
            System.out.println("---");
        }

        // Cari saldo tertinggi dan terendah
        Rekening maxSaldo = Collections.max(rekeningList, Comparator.comparing(Rekening::getSaldo));
        Rekening minSaldo = Collections.min(rekeningList, Comparator.comparing(Rekening::getSaldo));

        System.out.println("Rekening dengan saldo tertinggi:");
        maxSaldo.tampilkanInfo();
        System.out.println("Rekening dengan saldo terendah:");
        minSaldo.tampilkanInfo();

        // Opsional: Transfer antar rekening
        System.out.println("\n=== Transfer Antar Rekening ===");
        transfer(tabungan, giro, 50000); // Tabungan ke Giro, no biaya
        transfer(giro, tabungan, 25000); // Giro ke Tabungan, biaya 5000
    }

    public static void transfer(Rekening dari, Rekening ke, double jumlah) {
        if (dari instanceof Giro && ke instanceof Tabungan) {
            double biaya = 5000;
            dari.tarik(jumlah + biaya);
            ke.setor(jumlah);
        } else {
            dari.tarik(jumlah);
            ke.setor(jumlah);
        }
    }
}