<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html>
<head>
    <title>Danh sách khách hàng</title>
    <c:import url="../layout/library.jsp"/>
</head>

<body>
<c:import url="../layout/navbar.jsp"/>

<h1>Danh Sách Khách Hàng</h1>
<a class="btn btn-sm btn-success" href="/khach-hang?action=add">Thêm mới khách hàng</a>
<h5>${param.mess}</h5>
<table class="table table-dark table-striped">
    <tr>
        <th>ID</th>
        <th>Tên</th>
        <th>Ngày Sinh</th>
        <th>Địa Chỉ</th>
        <th>Ảnh</th>
        <th>Hành động</th>
    </tr>
    <c:forEach var="khachhang" items="${khachHangList}" varStatus="status">
        <tr>
            <td>${khachhang.id}</td>
            <td>${khachhang.ten}</td>
            <td>${khachhang.ngaySinh}</td>
            <td>${khachhang.diaChi}</td>
            <td>
                <img src="${khachhang.anh}" width="70" height="70">
            </td>
            <td>
                <a class="btn btn-warning btn-sm"
                   href="/khach-hang?action=edit&id=${khachhang.id}">
                    Chỉnh sửa
                </a>


                <button onclick="getInfoToDelete('${khachhang.id}', '${khachhang.ten}')"
                        type="button" class="btn btn-danger btn-sm"
                        data-bs-toggle="modal" data-bs-target="#exampleModal">Xóa
                </button>
            </td>
        </tr>
    </c:forEach>

    <c:if test="${empty khachHangList}">
        <tr>
            <td colspan="7" class="text-center">Danh sách trống</td>
        </tr>
    </c:if>

</table>

<!-- Modal -->
<div class="modal fade" id="exampleModal" tabindex="-1" aria-labelledby="exampleModalLabel" aria-hidden="true">
    <div class="modal-dialog">
        <div class="modal-content">

            <form action="/khach-hang" method="post">
                <input type="hidden" name="action" value="delete">

                <div class="modal-header">
                    <h1 class="modal-title fs-5" id="exampleModalLabel">Xóa khách hàng</h1>
                    <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                </div>

                <div class="modal-body">
                    <input type="hidden" name="deleteId" id="deleteId">
                    Bạn có muốn xóa khách hàng: <span id="deleteName" class="text-danger"></span> ?
                </div>

                <div class="modal-footer">
                    <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Hủy</button>
                    <button type="submit" class="btn btn-primary">Xóa</button>
                </div>
            </form>

        </div>
    </div>
</div>

<script>
    function getInfoToDelete(id, name) {
        document.getElementById("deleteId").value = id;
        document.getElementById("deleteName").innerHTML = name;
    }
</script>

</body>
</html>
