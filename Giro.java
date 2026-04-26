public class Giro extends Rekening {
    private double limitPenarikan;

    public Giro(String namaPemilik, String nomorRekening, double saldo, double limitPenarikan) {
        super(namaPemilik, nomorRekening, saldo);
        this.limitPenarikan = limitPenarikan;
    }

    @Override
    public void tarik(double jumlah) {
        if (jumlah <= saldo + limitPenarikan) {
            saldo -= jumlah;
            System.out.println("Tarik dari giro sebesar Rp " + jumlah + " berhasil. Saldo sekarang: Rp " + saldo);
        } else {
            System.out.println("Penarikan melebihi limit giro. Limit: Rp " + limitPenarikan);
        }
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Limit Penarikan: Rp " + limitPenarikan);
    }
}