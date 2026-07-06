package com.laundryku.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.laundryku.R;
import java.util.ArrayList;
import java.util.List;

public class PesananAdapter extends RecyclerView.Adapter<PesananAdapter.ViewHolder> {

    private final List<PesananDummy> listPesanan = new ArrayList<>();

    public PesananAdapter() {
        // Di sini kita masukkan gambar drawable yang berbeda untuk setiap jenis pesanan
        listPesanan.add(new PesananDummy("Cuci + Setrika", "3 Kg • 12 Mei 2024", "Rp 30.000", "DIPROSES", "14 Mei 2024", R.drawable.iron));
        listPesanan.add(new PesananDummy("Cuci Sepatu", "1 Pasang • 10 Mei 2024", "Rp 35.000", "SELESAI", "11 Mei 2024", R.drawable.shoe));
        listPesanan.add(new PesananDummy("Cuci Selimut", "2 Lembar • 09 Mei 2024", "Rp 40.000", "SELESAI", "10 Mei 2024", R.drawable.blanket));
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_pesanan, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        PesananDummy pesanan = listPesanan.get(position);

        holder.tvJenis.setText(pesanan.getJenis());
        holder.tvDetail.setText(pesanan.getDetail());
        holder.tvHarga.setText(pesanan.getHarga());
        holder.tvStatus.setText(pesanan.getStatus());
        holder.tvEstimasi.setText(pesanan.getEstimasi());

        // PERUBAHAN UTAMA: Gambar dipasang dinamis sesuai data ikon masing-masing baris
        holder.imgPesanan.setImageResource(pesanan.getIkon());
    }

    @Override
    public int getItemCount() {
        return listPesanan.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imgPesanan;
        TextView tvJenis, tvDetail, tvHarga, tvStatus, tvEstimasi;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            imgPesanan = itemView.findViewById(R.id.img_pesanan);
            tvJenis = itemView.findViewById(R.id.tv_pesanan_jenis);
            tvDetail = itemView.findViewById(R.id.tv_pesanan_detail);
            tvHarga = itemView.findViewById(R.id.tv_pesanan_harga);
            tvStatus = itemView.findViewById(R.id.tv_status);
            tvEstimasi = itemView.findViewById(R.id.tv_estimasi);
        }
    }

    private static class PesananDummy {
        private final String jenis;
        private final String detail;
        private final String harga;
        private final String status;
        private final String estimasi;
        private final int ikon; // Ditambahkan variabel int untuk ID gambar

        public PesananDummy(String jenis, String detail, String harga, String status, String estimasi, int ikon) {
            this.jenis = jenis;
            this.detail = detail;
            this.harga = harga;
            this.status = status;
            this.estimasi = estimasi;
            this.ikon = ikon;
        }

        public String getJenis() { return jenis; }
        public String getDetail() { return detail; }
        public String getHarga() { return harga; }
        public String getStatus() { return status; }
        public String getEstimasi() { return estimasi; }
        public int getIkon() { return ikon; } // Getter untuk mengambil ikon
    }
}