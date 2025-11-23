package UAS;

import java.util.ArrayList;

public class Transaksi {

    private ArrayList<Produk> daftarProduk = new ArrayList<>();

    public void tambahProduk(Produk p) {
        daftarProduk.add(p);
    }

    public void tampilkanProduk() {
        if (daftarProduk.isEmpty()) {
            System.out.println("Belum ada produk.");
            return;
        }
        for (Produk p : daftarProduk) {
            p.info();
        }
    }

    public Produk cariProduk(String kode) {
        for (Produk p : daftarProduk) {
            if (p.getKodeProduk().equalsIgnoreCase(kode)) {
                return p;
            }
        }
        return null;
    }

    public boolean ubahHarga(String kode, double hargaBaru) {
        Produk p = cariProduk(kode);
        if (p != null) {
            p.setHarga(hargaBaru);
            return true;
        }
        return false;
    }

    public boolean cekProduk(String kode) {
        return cariProduk(kode) != null;
    }
}

