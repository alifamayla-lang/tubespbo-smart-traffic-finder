package com.smarttraffic.model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/smarttraffic_finder?createDatabaseIfNotExist=true&serverTimezone=Asia/Jakarta";
    private static final String USER = "root";
    private static final String PASSWORD = "";
    private static Connection conn;
    private static boolean schemaChecked = false;

    public static Connection getConnection() throws SQLException {
        if (conn == null || conn.isClosed()) {
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                conn = DriverManager.getConnection(URL, USER, PASSWORD);
            } catch (ClassNotFoundException e) {
                throw new SQLException("MySQL JDBC Driver belum ditemukan. Pastikan dependency mysql-connector-j ada di pom.xml.", e);
            }
        }

        if (!schemaChecked) {
            ensureSchema(conn);
            schemaChecked = true;
        }

        return conn;
    }

    private static void ensureSchema(Connection connection) throws SQLException {
        try (Statement stmt = connection.createStatement()) {
            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS admins_v2 ("
                    + "id_admin INT(11) NOT NULL AUTO_INCREMENT,"
                    + "nama VARCHAR(100) NOT NULL,"
                    + "username VARCHAR(50) NOT NULL,"
                    + "password VARCHAR(255) NOT NULL,"
                    + "role ENUM('admin','petugas') NOT NULL DEFAULT 'admin',"
                    + "PRIMARY KEY (id_admin),"
                    + "UNIQUE KEY username (username)"
                    + ") ENGINE=InnoDB DEFAULT CHARSET=latin1");

            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS laporan_v2 ("
                    + "id_laporan INT(11) NOT NULL AUTO_INCREMENT,"
                    + "nama_pelapor VARCHAR(100) NOT NULL,"
                    + "jenis_insiden VARCHAR(50) NOT NULL,"
                    + "lokasi VARCHAR(150) NOT NULL,"
                    + "deskripsi TEXT NOT NULL,"
                    + "status VARCHAR(30) DEFAULT 'Menunggu',"
                    + "petugas_lapangan VARCHAR(100) DEFAULT NULL,"
                    + "tanggal_lapor DATETIME DEFAULT CURRENT_TIMESTAMP,"
                    + "PRIMARY KEY (id_laporan)"
                    + ") ENGINE=InnoDB DEFAULT CHARSET=latin1");

            addColumnIfMissing(connection, "laporan_v2", "petugas_lapangan", "petugas_lapangan VARCHAR(100) DEFAULT NULL");

            stmt.executeUpdate("INSERT IGNORE INTO admins_v2 (id_admin, nama, username, password, role) VALUES "
                    + "(1,'Admin Smart Traffic','admin','admin123','admin'),"
                    + "(2,'Andi','andi','petugas123','petugas'),"
                    + "(3,'Rudi','rudi','petugas123','petugas'),"
                    + "(4,'Deni','deni','petugas123','petugas'),"
                    + "(5,'Siti','siti','petugas123','petugas')");
        }
    }

    private static void addColumnIfMissing(Connection connection, String tableName, String columnName, String columnDefinition) throws SQLException {
        String sql = "SELECT COUNT(*) FROM information_schema.columns "
                + "WHERE table_schema = DATABASE() AND table_name = '" + tableName + "' AND column_name = '" + columnName + "'";
        try (Statement stmt = connection.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next() && rs.getInt(1) == 0) {
                try (Statement alter = connection.createStatement()) {
                    alter.executeUpdate("ALTER TABLE " + tableName + " ADD COLUMN " + columnDefinition);
                }
            }
        }
    }
}
