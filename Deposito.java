public class Deposito extends Rekening {
    private int jangkaWaktuBulan;
    private double sukuBunga;

    public Deposito(String namaPemilik, String nomorRekening, double saldo, int jangkaWaktuBulan, double sukuBunga) {
        super(namaPemilik, nomorRekening, saldo);
        this.jangkaWaktuBulan = jangkaWaktuBulan;
        this.sukuBunga = sukuBunga;
    }

    public void hitungBunga() {
        double bunga = saldo * (sukuBunga / 100) * (jangkaWaktuBulan / 12.0);
        saldo += bunga;
        System.out.println("Bunga deposito selama " + jangkaWaktuBulan + " bulan: Rp " + bunga + ". Saldo sekarang: Rp " + saldo);
    }

    @Override
    public void tarik(double jumlah) {
        double denda = saldo * 0.10;
        saldo -= denda;
        System.out.println("Penarikan sebelum jatuh tempo. Denda 10%: Rp " + denda + ". Saldo sekarang: Rp " + saldo);
        // Asumsi penarikan penuh setelah denda
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Jangka Waktu: " + jangkaWaktuBulan + " bulan");
        System.out.println("Suku Bunga: " + sukuBunga + "%");
    }
}