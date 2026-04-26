public class Tabungan extends Rekening {
    private double bungaTahunan;

    public Tabungan(String namaPemilik, String nomorRekening, double saldo, double bungaTahunan) {
        super(namaPemilik, nomorRekening, saldo);
        this.bungaTahunan = bungaTahunan;
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Bunga Tahunan: " + bungaTahunan + "%");
    }

    public void hitungBunga(int bulan) {
        double bungaBulanan = (bungaTahunan / 100) / 12;
        double bunga = saldo * bungaBulanan * bulan;
        saldo += bunga;
        System.out.println("Bunga selama " + bulan + " bulan: Rp " + bunga + ". Saldo sekarang: Rp " + saldo);
    }
}