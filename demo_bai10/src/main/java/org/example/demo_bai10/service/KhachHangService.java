package org.example.demo_bai10.service;

import org.example.demo_bai10.entity.KhachHang;
import org.example.demo_bai10.repository.IKhachHangRepository;
import org.example.demo_bai10.repository.KhachHangRepository;

import java.util.List;

public class KhachHangService implements IKhachHangService{
    private IKhachHangRepository khachHangRepositories = new KhachHangRepository();
    @Override
    public List<KhachHang> findAll() {
        return khachHangRepositories.findAll();
    }

    @Override
    public KhachHang findById(int id) {
        return khachHangRepositories.findById(id);
    }

    @Override
    public void save(KhachHang khachHang) {
        khachHangRepositories.save(khachHang);
    }

    @Override
    public boolean deleteById(int id) {
        return khachHangRepositories.deleteById(id);
    }

    @Override
    public boolean update(KhachHang khachHang) {
        return khachHangRepositories.update(khachHang);
    }

    @Override
    public boolean add(KhachHang khachHang) {
        return khachHangRepositories.add(khachHang);
    }
}
