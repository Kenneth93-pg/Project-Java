package UAS;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Transaksi transaksi = new Transaksi();

        while (true) {
            System.out.println("\n=== KATALOG PRODUK TOKO ===");
            System.out.println("1. Tambah Produk");
            System.out.println("2. Tampilkan Produk");
            System.out.println("3. Cari Produk");
            System.out.println("4. Ubah Harga Produk");
            System.out.println("5. Cek Status Produk");
            System.out.println("6. Keluar");
            System.out.print("Pilih: ");
            int pilih = in.nextInt();
            in.nextLine();

            switch (pilih) {

                case 1:
                    System.out.println("1. Elektronik");
                    System.out.println("2. Pakaian");
                    System.out.print("Pilih kategori: ");
                    int jenis = in.nextInt();
                    in.nextLine();

                    System.out.print("Nama: ");
                    String nama = in.nextLine();
                    System.out.print("Harga: ");
                    double harga = in.nextDouble();
                    in.nextLine();
                    System.out.print("Kode Produk: ");
                    String kode = in.nextLine();

                    if (jenis == 1) {
                        System.out.print("Garansi (tahun): ");
                        int g = in.nextInt();
                        transaksi.tambahProduk(new ProdukElektronik(nama, harga, kode, g));
                    } else {
                        System.out.print("Ukuran: ");
                        String u = in.nextLine();
                        transaksi.tambahProduk(new ProdukPakaian(nama, harga, kode, u));
                    }
                    System.out.println("Produk berhasil ditambahkan!");
                    break;

                case 2:
                    transaksi.tampilkanProduk();
                    break;

                case 3:
                    System.out.print("Masukkan kode: ");
                    String cari = in.nextLine();
                    Produk ditemukan = transaksi.cariProduk(cari);
                    if (ditemukan != null) ditemukan.info();
                    else System.out.println("Produk tidak ditemukan.");
                    break;

                case 4:
                    System.out.print("Kode produk: ");
                    String k = in.nextLine();
                    System.out.print("Harga baru: ");
                    double h = in.nextDouble();
                    if (transaksi.ubahHarga(k, h)) System.out.println("Harga berhasil diubah!");
                    else System.out.println("Produk tidak ditemukan.");
                    break;

                case 5:
                    System.out.print("Kode produk: ");
                    String cek = in.nextLine();
                    if (transaksi.cekProduk(cek)) System.out.println("Produk TERSEDIA.");
                    else System.out.println("Produk TIDAK ADA.");
                    break;

                case 6:
                    System.out.println("Terima kasih telah belanja");
                    return;

                default:
                    System.out.println("Pilihan tidak valid.");
            }
        }
    }
}
