package latihan1;

/**
 * Class Abstrak: Hewan
 * Tidak dapat dibuat objeknya langsung (tidak bisa "new Hewan()")
 * Mendefinisikan method bersuara() sebagai abstrak yang wajib
 * diimplementasikan oleh setiap subclass konkret.
 */
public abstract class HewanBiasa {
    protected String nama;

    public HewanBiasa (String nama) {
        this.nama = nama;
    }

    // Method abstrak: Hanya deklarasi, tidak ada implementasi (body)
    public abstract void bersuara();

    // Method konkret: Memiliki implementasi, diwarisi oleh semua subclass
    public void makan() {
        System.out.println(nama + " sedang makan");
    }

    public void tidur() {
        System.out.println(nama + " sedang tidur");
    }
}