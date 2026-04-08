<%--
  Created by IntelliJ IDEA.
  User: shank
  Date: 08/04/2026
  Time: 9:21 CH
  To change this template use File | Settings | File Templates.
--%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Danh sách món ăn</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; }
        .info { color: blue; font-weight: bold; }
    </style>
</head>
<body>
<h1>KẾT QUẢ TÌM KIẾM THỰC ĐƠN</h1>
<p>Thông báo: <span class="info">${msg}</span></p>

<ul>
    <li>Loại món ăn đang chọn: <b>${cat}</b></li>
    <li>Số lượng hiển thị tối đa: <b>${lim}</b> món</li>
</ul>

<hr>
<p><i>Hệ thống nhà hàng quản lý bởi: Sơn</i></p>
</body>
</html>
