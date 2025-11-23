package UAS;

public class ProdukElektronik extends Produk {
    private int garansiTahun;

    public ProdukElektronik(String nama, double harga, String kodeProduk, int garansiTahun) {
        super(nama, harga, kodeProduk);
        this.garansiTahun = garansiTahun;
    }

    public int getGaransiTahun() { return garansiTahun; }
    public void setGaransiTahun(int garansiTahun) { this.garansiTahun = garansiTahun; }

    @Override
    public String getKategori() {
        return "Elektronik";
    }
}
