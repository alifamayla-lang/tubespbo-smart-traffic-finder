package com.smarttraffic.model;

import java.sql.Timestamp;

public class Laporan {
    private int idLaporan;
    private String namaPelapor;
    private String jenisInsiden;
    private String lokasi;
    private String deskripsi;
    private String status;
    private String petugasLapangan;
    private Timestamp tanggalLapor;

    public Laporan(String namaPelapor, String jenisInsiden, String lokasi, String deskripsi) {
        this(0, namaPelapor, jenisInsiden, lokasi, deskripsi, "Menunggu", null, null);
    }

    public Laporan(int idLaporan, String namaPelapor, String jenisInsiden, String lokasi,
                   String deskripsi, String status, String petugasLapangan, Timestamp tanggalLapor) {
        this.idLaporan = idLaporan;
        this.namaPelapor = namaPelapor;
        this.jenisInsiden = jenisInsiden;
        this.lokasi = lokasi;
        this.deskripsi = deskripsi;
        this.status = status;
        this.petugasLapangan = petugasLapangan;
        this.tanggalLapor = tanggalLapor;
    }

    public int getIdLaporan() {
        return idLaporan;
    }

    public void setIdLaporan(int idLaporan) {
        this.idLaporan = idLaporan;
    }

    public String getNamaPelapor() {
        return namaPelapor;
    }

    public String getJenisInsiden() {
        return jenisInsiden;
    }

    public String getLokasi() {
        return lokasi;
    }

    public String getDeskripsi() {
        return deskripsi;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getPetugasLapangan() {
        return petugasLapangan;
    }

    public void setPetugasLapangan(String petugasLapangan) {
        this.petugasLapangan = petugasLapangan;
    }

    public Timestamp getTanggalLapor() {
        return tanggalLapor;
    }
}
