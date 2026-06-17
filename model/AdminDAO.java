package com.smarttraffic.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AdminDAO {

    public Admin login(String username, String password) throws SQLException {
        String sql = "SELECT id_admin, nama, username, role FROM admins_v2 "
                + "WHERE username = ? AND password = ? AND role = 'admin'";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, username);
            stmt.setString(2, password);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Admin(
                            rs.getInt("id_admin"),
                            rs.getString("nama"),
                            rs.getString("username"),
                            rs.getString("role")
                    );
                }
            }
        }
        return null;
    }
}
