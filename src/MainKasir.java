import java.util.Scanner;

/**
 * Kelas Barang digunakan untuk menyimpan data barang dan menghitung total harga,
 * diskon, serta total akhir pembayaran.
 */
class Barang {
    // Atribut barang
    private String nama;
    private double harga;
    private int jumlah;

    // Konstanta diskon
    private static final double DISCOUNT_RATE = 0.1;
    private static final double DISCOUNT_THRESHOLD = 100000;

    /**
     * Konstruktor Barang untuk menginisialisasi data barang.
     *
     * @param nama   Nama barang
     * @param harga  Harga satuan barang
     * @param jumlah Jumlah barang yang dibeli
     */
    public Barang(String nama, double harga, int jumlah) {
        this.nama = nama;
        this.harga = harga;
        this.jumlah = jumlah;
    }

    /** @return nama barang */
    public String getNama() { return nama; }

    /** @return harga barang */
    public double getHarga() { return harga; }

    /** @return jumlah barang yang dibeli */
    public int getJumlah() { return jumlah; }

    /**
     * Menghitung total harga sebelum diskon.
     *
     * @return total harga (harga * jumlah)
     */
    public double hitungTotal() {
        return harga * jumlah;
    }

    /**
     * Menghitung besar diskon jika total harga melebihi batas minimum.
     *
     * @return nilai diskon (10% dari total jika lebih dari Rp100.000)
     */
    public double hitungDiskon() {
        return hitungTotal() > DISCOUNT_THRESHOLD ? hitungTotal() * DISCOUNT_RATE : 0;
    }

    /**
     * Menghitung total harga akhir setelah diskon diterapkan.
     *
     * @return total harga setelah diskon
     */
    public double hitungTotalAkhir() {
        return hitungTotal() - hitungDiskon();
    }

    /** Menampilkan struk pembayaran di layar. */
    public void tampilkanStruk() {
        System.out.println("===== STRUK PEMBAYARAN =====");
        System.out.println("Nama Barang : " + nama);
        System.out.println("Harga Barang : " + harga);
        System.out.println("Jumlah : " + jumlah);
        System.out.println("Total : " + hitungTotal());
        System.out.println("Diskon : " + hitungDiskon());
        System.out.println("Total Bayar : " + hitungTotalAkhir());
    }
}

/**
 * Kelas utama MainKasir digunakan sebagai titik masuk program (main method).
 * Program meminta input data barang, kemudian menampilkan struk pembayaran.
 */
public class MainKasir {
    /**
     * Method utama program kasir.
     *
     * @param args argumen command line (tidak digunakan)
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan nama barang: ");
        String nama = sc.nextLine();
        System.out.print("Masukkan harga barang: ");
        double harga = sc.nextDouble();
        System.out.print("Masukkan jumlah: ");
        int jumlah = sc.nextInt();

        Barang barang = new Barang(nama, harga, jumlah);
        barang.tampilkanStruk();

        sc.close();
    }
}