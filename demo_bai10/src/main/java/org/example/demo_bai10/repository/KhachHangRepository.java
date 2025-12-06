package org.example.demo_bai10.repository;

import org.example.demo_bai10.entity.KhachHang;
import org.example.demo_bai10.util.ConnectDB;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class KhachHangRepository implements IKhachHangRepository {
    private static final String INSERT_INTO = "INSERT INTO khachhang (ten, ngaySinh, diaChi, anh) VALUES (?, ?, ?, ?)";
    private  final String SELECT_ALL = "select* from khachhang;";
    private static final String UPDATE_SQL = "UPDATE khachhang SET ten=?, ngaySinh=?, diaChi=?, anh=? WHERE id=?";
    private static final String DELETE_SQL = "DELETE FROM khachhang WHERE id = ?";


    private List<KhachHang> khachHangList = new ArrayList<>();
    @Override
    public List<KhachHang> findAll() {
        List<KhachHang> khachHangList = new ArrayList<>();
        try(Connection connection = ConnectDB.getConnectDB()) {
            PreparedStatement preparedStatement = connection.prepareStatement(SELECT_ALL);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()){
                int id = resultSet.getInt("id");
                String ten = resultSet.getString("ten");
                String ngaySinh = resultSet.getString("ngaySinh");
                String diaChi = resultSet.getString("diaChi");
                String anh = resultSet.getString("anh");

                KhachHang khachHang = new KhachHang(id, ten, ngaySinh, diaChi, anh);
                khachHangList.add(khachHang);
            }
        } catch (SQLException e) {
            System.out.println("Loi truy van du lieu");
        }
        return khachHangList;
    }
    @Override
    public boolean add(KhachHang khachHang) {
        try(Connection connection = ConnectDB.getConnectDB()) {
            PreparedStatement preparedStatement = connection.prepareStatement(INSERT_INTO);
            preparedStatement.setString(1, khachHang.getTen());
            preparedStatement.setString(2, khachHang.getNgaySinh());
            preparedStatement.setString(3, khachHang.getDiaChi());
            preparedStatement.setString(4, khachHang.getAnh());
            int effectRow = preparedStatement.executeUpdate();
            return effectRow == 0;
        } catch (SQLException e) {
            System.out.println("Loi truy van du lieu");
        }
        return false;
    }

    @Override
    public KhachHang findById(int id) {
        for (KhachHang khachHang : khachHangList) {
            if (khachHang.getId() == id) {
                return khachHang;
            }
        }
        return null;
    }

    @Override
    public void save(KhachHang khachHang) {
        khachHangList.add(khachHang);
    }

    @Override
    public boolean deleteById(int id) {
        for (int i = 0; i < khachHangList.size(); i++) {
            if (khachHangList.get(i).getId() == id) {
                khachHangList.remove(i);
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean update(KhachHang khachHang) {
        for (int i = 0; i < khachHangList.size(); i++) {
            if (khachHangList.get(i).getId() == khachHang.getId()) {
                khachHangList.set(i, khachHang);
                return true;
            }
        }
        return false;
    }



}
