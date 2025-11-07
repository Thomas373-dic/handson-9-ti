package latihan2;

public class TransferBank implements Pembayaran {
    private String rekening;

    public TransferBank(String rekening) {
        this.rekening = rekening;
    }

    @Override
    public void bayar(double jumlah) {
        System.out.println("Processing Bank Transfer payment: Rp " + jumlah);
        System.out.println("Payment successful via Bank Transfer");
    }
}