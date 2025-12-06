<%--
  Created by IntelliJ IDEA.
  User: LE NHAT
  Date: 05/12/2025
  Time: 9:43 CH
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html>
<head>
  <title>Sửa khách hàng</title>
  <c:import url="../layout/library.jsp"/>
</head>

<body>
<c:import url="../layout/navbar.jsp"/>

<div class="container mt-4">
  <h2>Sửa thông tin khách hàng</h2>

  <form action="/khach-hang?action=update" method="post">

    <!-- ID phải hidden -->
    <input type="hidden" name="id" value="${khachHang.id}">

    <div class="mb-3">
      <label>Tên:</label>
      <input type="text" name="ten" class="form-control" value="${khachHang.ten}" required>
    </div>

    <div class="mb-3">
      <label>Ngày sinh:</label>
      <input type="date" name="ngaySinh" class="form-control" value="${khachHang.ngaySinh}" required>
    </div>

    <div class="mb-3">
      <label>Địa chỉ:</label>
      <input type="text" name="diaChi" class="form-control" value="${khachHang.diaChi}" required>
    </div>

    <div class="mb-3">
      <label>Ảnh:</label>
      <input type="text" name="anh" class="form-control" value="${khachHang.anh}">
    </div>

    <button type="submit" class="btn btn-primary">Lưu lại</button>
    <a href="/khach-hang" class="btn btn-secondary">Hủy</a>
  </form>
</div>

</body>
</html>
