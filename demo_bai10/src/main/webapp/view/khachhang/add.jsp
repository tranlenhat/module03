<%--
  Created by IntelliJ IDEA.
  User: LE NHAT
  Date: 28/11/2025
  Time: 5:08 CH
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Thêm mới khách hàng</title>
    <c:import url="../layout/library.jsp"/>
</head>

<body>
<c:import url="../layout/navbar.jsp"/>

<div class="container mt-4">
    <h2 class="mb-4">Thêm Mới Khách Hàng</h2>
    <form action="/khach-hang?action=add" method="post" class="row g-3">
        <!-- action để servlet biết đang thêm -->
        <input type="hidden" name="action" value="add">

        <div class="col-md-6">
            <label class="form-label">ID</label>
            <input type="number" class="form-control" name="id" required>
        </div>

        <div class="col-md-6">
            <label class="form-label">Tên khách hàng</label>
            <input type="text" class="form-control" name="ten" required>
        </div>

        <div class="col-md-6">
            <label class="form-label">Ngày sinh</label>
            <input type="date" class="form-control" name="ngaySinh" required>
        </div>

        <div class="col-md-6">
            <label class="form-label">Địa chỉ</label>
            <input type="text" class="form-control" name="diaChi" required>
        </div>

        <div class="col-md-12">
            <label class="form-label">Ảnh (URL ảnh)</label>
            <input type="text" class="form-control" name="anh" placeholder="https://example.com/img.jpg" required>
        </div>

        <div class="col-12 d-flex gap-2 mt-3">
            <button type="submit" class="btn btn-primary">Thêm mới</button>
            <a href="/khach-hang" class="btn btn-secondary">Quay lại</a>
        </div>

    </form>
</div>
</body>
</html>

