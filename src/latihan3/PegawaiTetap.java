package latihan3;

public class PegawaiTetap extends Pegawai {
    private double bonusTahunan;

    public PegawaiTetap(String nama, double gajiPokok, double bonusTahunan) {
        super(nama, gajiPokok); // memanggil constructor dari superclass Pegawai
        this.bonusTahunan = bonusTahunan;
    }

    @Override
    public void tampilkanInfo() {
        // gunakan super untuk memanggil method dari parent
        System.out.println("Pegawai Tetap: " + nama);
        System.out.println("Gaji Pokok: Rp " + gajiPokok);
        System.out.println("Bonus Tahunan: Rp " + bonusTahunan);
        System.out.println("Total Gaji: Rp " + (gajiPokok + bonusTahunan));
    }
}