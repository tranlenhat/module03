package org.example.demo_bai10.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.demo_bai10.entity.KhachHang;
import org.example.demo_bai10.service.IKhachHangService;
import org.example.demo_bai10.service.KhachHangService;

import java.io.IOException;
import java.util.List;

@WebServlet(name = "khachHangController", value = "/khach-hang")
public class KhachHangController extends HttpServlet {
    private IKhachHangService khachHangService = new KhachHangService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if (action == null) {
            action = "";
        }
        switch (action) {
            case "add":
                req.getRequestDispatcher("/view/khachhang/add.jsp").forward(req, resp);
                break;
            case "edit":
                int idEdit = Integer.parseInt(req.getParameter("id"));
                KhachHang khachHang = khachHangService.findById(idEdit);
                req.setAttribute("khachHang", khachHang);
                req.getRequestDispatcher("/view/khachhang/edit.jsp").forward(req,resp);
                break;
            default:
                List<KhachHang> khachHangList = khachHangService.findAll();
                req.setAttribute("khachHangList", khachHangList);
                req.getRequestDispatcher("/view/khachhang/list.jsp").forward(req, resp);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if (action == null) {
            action = "";
        }
        switch (action) {
            case "add":
                save(req, resp);
                break;
            case "delete":
                deleteById(req,resp);
                break;
            case "update":
                update(req,resp);
                break;
            default:
        }
    }

    private void update(HttpServletRequest req, HttpServletResponse resp) {
        int id = Integer.parseInt(req.getParameter("id"));
        String ten = req.getParameter("ten");
        String ngaySinh = req.getParameter("ngaySinh");
        String diaChi = req.getParameter("diaChi");
        String anh = req.getParameter("anh");

        KhachHang khachHang = new KhachHang(id,ten,ngaySinh,diaChi,anh);

        khachHangService.update(khachHang);
        try {
            resp.sendRedirect("/khach-hang");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private void deleteById(HttpServletRequest req, HttpServletResponse resp) {
        int deleteId = Integer.parseInt(req.getParameter("deleteId"));
        Boolean isSuccess = khachHangService.deleteById(deleteId);
        String mess = isSuccess? "Xoa thanh cong":"Xoá that bai";
        try {
            resp.sendRedirect("/khach-hang?mess=" + mess);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private void save(HttpServletRequest req, HttpServletResponse resp) {
        int id = Integer.parseInt(req.getParameter("id"));
        String ten = req.getParameter("ten");
        String ngaySinh = req.getParameter("ngaySinh");
        String diaChi = req.getParameter("diaChi");
        String anh = req.getParameter("anh");
        KhachHang khachHang = new KhachHang(id, ten, ngaySinh, diaChi, anh);
        boolean isSuccess = khachHangService.add(khachHang);
        String mess = isSuccess ? "Them moi thanh cong" : "Them moi that bai";
        try {
            resp.sendRedirect("/khach-hang?mess=" + mess);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
