package com.smarttraffic.model;

public class Admin {
    private int idAdmin;
    private String nama;
    private String username;
    private String role;

    public Admin(int idAdmin, String nama, String username, String role) {
        this.idAdmin = idAdmin;
        this.nama = nama;
        this.username = username;
        this.role = role;
    }

    public int getIdAdmin() {
        return idAdmin;
    }

    public String getNama() {
        return nama;
    }

    public String getUsername() {
        return username;
    }

    public String getRole() {
        return role;
    }
}
