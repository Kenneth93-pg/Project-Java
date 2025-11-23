package UAS;

public class Produk {
    private String nama;
    private double harga;
    private String kodeProduk;

    public Produk(String nama, double harga, String kodeProduk) {
        this.nama = nama;
        this.harga = harga;
        this.kodeProduk = kodeProduk;
    }

    // Getter & Setter
    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }

    public double getHarga() { return harga; }
    public void setHarga(double harga) { this.harga = harga; }

    public String getKodeProduk() { return kodeProduk; }
    public void setKodeProduk(String kodeProduk) { this.kodeProduk = kodeProduk; }

    // Method tambahan
    public void info() {
        System.out.println("Kode: " + kodeProduk + " | Nama: " + nama + " | Harga: " + harga);
    }

    public String getKategori() {
        return "Umum";
    }

    
}
