package com.laundryku.data;

public class LayananModel {
    private String nama;
    private int harga;
    private String satuan;
    private int ikon; // 1. Tambahkan variabel untuk menampung ID gambar

    // 2. Sesuaikan Constructor agar menerima data ikon
    public LayananModel(String nama, int harga, String satuan, int ikon) {
        this.nama = nama;
        this.harga = harga;
        this.satuan = satuan;
        this.ikon = ikon;
    }

    // 3. Tambahkan fungsi Getter untuk mengambil data ikon
    public String getNama() { return nama; }
    public int getHarga() { return harga; }
    public String getSatuan() { return satuan; }
    public int getIkon() { return ikon; }
}