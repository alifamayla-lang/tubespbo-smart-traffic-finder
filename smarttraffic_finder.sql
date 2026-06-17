CREATE DATABASE IF NOT EXISTS smarttraffic_finder;
USE smarttraffic_finder;

CREATE TABLE IF NOT EXISTS admins_v2 (
    id_admin INT(11) NOT NULL AUTO_INCREMENT,
    nama VARCHAR(100) NOT NULL,
    username VARCHAR(50) NOT NULL,
    password VARCHAR(255) NOT NULL,
    role ENUM('admin', 'petugas') NOT NULL DEFAULT 'admin',
    PRIMARY KEY (id_admin),
    UNIQUE KEY username (username)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

CREATE TABLE IF NOT EXISTS laporan_v2 (
    id_laporan INT(11) NOT NULL AUTO_INCREMENT,
    nama_pelapor VARCHAR(100) NOT NULL,
    jenis_insiden VARCHAR(50) NOT NULL,
    lokasi VARCHAR(150) NOT NULL,
    deskripsi TEXT NOT NULL,
    status VARCHAR(30) DEFAULT 'Menunggu',
    petugas_lapangan VARCHAR(100) DEFAULT NULL,
    tanggal_lapor DATETIME DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id_laporan)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

INSERT INTO admins_v2 (id_admin, nama, username, password, role) VALUES
(1, 'Admin Smart Traffic', 'admin', 'admin123', 'admin'),
(2, 'Andi', 'andi', 'petugas123', 'petugas'),
(3, 'Rudi', 'rudi', 'petugas123', 'petugas'),
(4, 'Deni', 'deni', 'petugas123', 'petugas'),
(5, 'Siti', 'siti', 'petugas123', 'petugas')
ON DUPLICATE KEY UPDATE
    nama = VALUES(nama),
    password = VALUES(password),
    role = VALUES(role);

INSERT INTO laporan_v2
    (id_laporan, nama_pelapor, jenis_insiden, lokasi, deskripsi, status, petugas_lapangan, tanggal_lapor)
VALUES
    (1, 'Budi Santoso', 'Kemacetan', 'Jl. Sudirman depan halte pusat kota', 'Arus kendaraan padat dan lampu lalu lintas tidak sinkron.', 'Menunggu', NULL, '2026-06-17 08:15:00'),
    (2, 'Maya Putri', 'Kecelakaan', 'Simpang Tiga Melati', 'Terjadi tabrakan ringan antara motor dan mobil, perlu penanganan petugas.', 'Diverifikasi', 'Andi', '2026-06-17 09:40:00'),
    (3, 'Rizky Maulana', 'Jalan Rusak', 'Jl. Merdeka KM 4', 'Lubang cukup besar di jalur kiri dan membahayakan pengendara.', 'Diproses', 'Rudi', '2026-06-17 10:25:00'),
    (4, 'Nadia Safitri', 'Hambatan Samping', 'Area Pasar Baru', 'Banyak kendaraan parkir sembarangan sehingga jalan menyempit.', 'Selesai', 'Siti', '2026-06-17 11:05:00')
ON DUPLICATE KEY UPDATE
    nama_pelapor = VALUES(nama_pelapor),
    jenis_insiden = VALUES(jenis_insiden),
    lokasi = VALUES(lokasi),
    deskripsi = VALUES(deskripsi),
    status = VALUES(status),
    petugas_lapangan = VALUES(petugas_lapangan),
    tanggal_lapor = VALUES(tanggal_lapor);
