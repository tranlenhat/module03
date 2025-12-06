package org.example.demo_bai10.repository;

import org.example.demo_bai10.entity.KhachHang;

import java.util.List;

public interface IKhachHangRepository {
    List<KhachHang> findAll();
    KhachHang findById(int id);
    void save(KhachHang khachHang);
    boolean deleteById(int id);
    boolean update(KhachHang khachHang);
    boolean add(KhachHang khachHang);
}
