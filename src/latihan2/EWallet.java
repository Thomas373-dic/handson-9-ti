package latihan2;

public class EWallet implements Pembayaran {
    private String nomorHP;

    public EWallet(String nomorHP) {
        this.nomorHP = nomorHP;
    }

    @Override
    public void bayar(double jumlah) {
        System.out.println("Processing E-Wallet payment: Rp " + jumlah);
        System.out.println("Payment successful via E-Wallet");
    }
}
