public class Rekening {
    protected String namaPemilik;
    protected String nomorRekening;
    protected double saldo;

    public Rekening(String namaPemilik, String nomorRekening, double saldo) {
        this.namaPemilik = namaPemilik;
        this.nomorRekening = nomorRekening;
        this.saldo = saldo;
    }

    public void setor(double jumlah) {
        saldo += jumlah;
        System.out.println("Setor tunai sebesar Rp " + jumlah + " berhasil. Saldo sekarang: Rp " + saldo);
    }

    public void setor(double jumlah, boolean transfer) {
        if (transfer) {
            double biayaAdmin = 2500;
            saldo += jumlah - biayaAdmin;
            System.out.println("Setor via transfer sebesar Rp " + jumlah + " dengan biaya admin Rp " + biayaAdmin + ". Saldo sekarang: Rp " + saldo);
        } else {
            setor(jumlah);
        }
    }

    public void tarik(double jumlah) {
        if (jumlah <= saldo) {
            saldo -= jumlah;
            System.out.println("Tarik tunai sebesar Rp " + jumlah + " berhasil. Saldo sekarang: Rp " + saldo);
        } else {
            System.out.println("Saldo tidak cukup untuk penarikan sebesar Rp " + jumlah);
        }
    }

    public void tampilkanInfo() {
        System.out.println("Nama Pemilik: " + namaPemilik);
        System.out.println("Nomor Rekening: " + nomorRekening);
        System.out.println("Saldo: Rp " + saldo);
    }

    public double getSaldo() {
        return saldo;
    }
}