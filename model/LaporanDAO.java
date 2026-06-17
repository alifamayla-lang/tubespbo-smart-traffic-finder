package com.smarttraffic.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class LaporanDAO implements OperasiDatabase<Laporan> {

    @Override
    public boolean tambah(Laporan laporan) throws SQLException {
        String sql = "INSERT INTO laporan_v2 "
                + "(nama_pelapor, jenis_insiden, lokasi, deskripsi, status) "
                + "VALUES (?, ?, ?, ?, 'Menunggu')";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, laporan.getNamaPelapor());
            stmt.setString(2, laporan.getJenisInsiden());
            stmt.setString(3, laporan.getLokasi());
            stmt.setString(4, laporan.getDeskripsi());

            int rows = stmt.executeUpdate();
            if (rows > 0) {
                try (ResultSet rs = stmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        laporan.setIdLaporan(rs.getInt(1));
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean ubah(Laporan laporan) throws SQLException {
        String sql = "UPDATE laporan_v2 SET status = ?, petugas_lapangan = ? WHERE id_laporan = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, laporan.getStatus());
            stmt.setString(2, laporan.getPetugasLapangan());
            stmt.setInt(3, laporan.getIdLaporan());
            return stmt.executeUpdate() > 0;
        }
    }

    @Override
    public boolean hapus(int id) throws SQLException {
        String sql = "DELETE FROM laporan_v2 WHERE id_laporan = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        }
    }

    @Override
    public ArrayList<Laporan> cariSemua() throws SQLException {
        ArrayList<Laporan> list = new ArrayList<>();
        String sql = "SELECT * FROM laporan_v2 ORDER BY tanggal_lapor DESC";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                list.add(mapResult(rs));
            }
        }
        return list;
    }

    @Override
    public Laporan cariById(int id) throws SQLException {
        String sql = "SELECT * FROM laporan_v2 WHERE id_laporan = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResult(rs);
                }
            }
        }
        return null;
    }

    public ArrayList<Laporan> cariBerdasarkanStatus(String status) throws SQLException {
        if ("Semua".equalsIgnoreCase(status)) {
            return cariSemua();
        }

        ArrayList<Laporan> list = new ArrayList<>();
        String sql = "SELECT * FROM laporan_v2 WHERE status = ? ORDER BY tanggal_lapor DESC";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, status);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    list.add(mapResult(rs));
                }
            }
        }
        return list;
    }

    public ArrayList<String> cariPetugas() throws SQLException {
        ArrayList<String> list = new ArrayList<>();
        String sql = "SELECT nama FROM admins_v2 WHERE role = 'petugas' ORDER BY nama";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                list.add(rs.getString("nama"));
            }
        }
        return list;
    }

    private Laporan mapResult(ResultSet rs) throws SQLException {
        return new Laporan(
                rs.getInt("id_laporan"),
                rs.getString("nama_pelapor"),
                rs.getString("jenis_insiden"),
                rs.getString("lokasi"),
                rs.getString("deskripsi"),
                rs.getString("status"),
                rs.getString("petugas_lapangan"),
                rs.getTimestamp("tanggal_lapor")
        );
    }
}
