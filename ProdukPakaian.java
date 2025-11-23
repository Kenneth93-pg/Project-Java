package UAS;

public class ProdukPakaian extends Produk {
    private String ukuran;

    public ProdukPakaian(String nama, double harga, String kodeProduk, String ukuran) {
        super(nama, harga, kodeProduk);
        this.ukuran = ukuran;
    }

    public String getUkuran() { return ukuran; }
    public void setUkuran(String ukuran) { this.ukuran = ukuran; }

    @Override
    public String getKategori() {
        return "Pakaian";
    }
}
