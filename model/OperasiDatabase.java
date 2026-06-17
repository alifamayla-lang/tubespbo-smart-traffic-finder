package com.smarttraffic.model;

import java.sql.SQLException;
import java.util.ArrayList;

public interface OperasiDatabase<T> {
    boolean tambah(T data) throws SQLException;

    boolean ubah(T data) throws SQLException;

    boolean hapus(int id) throws SQLException;

    ArrayList<T> cariSemua() throws SQLException;

    T cariById(int id) throws SQLException;
}
