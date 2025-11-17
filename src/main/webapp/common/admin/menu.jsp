<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8"%>
<%@include file="/common/taglib.jsp"%>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Admin - Quản lý Sân Bóng</title>
    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>

        .sidebar {
            min-width: 220px;
            max-width: 220px;
            background-color: #343a40;
            color: #fff;
            height: 100vh;
        }
        .sidebar a {
            color: #fff;
            text-decoration: none;
        }
        .sidebar a:hover {
            background-color: #495057;
            color: #fff;
        }
        .sidebar .nav-link.active {
            background-color: #007bff;
            color: #fff;
        }


    </style>
</head>
<body>


<div class="d-flex">
    <nav class="sidebar d-flex flex-column p-3">
        <h5>Menu</h5>
        <ul class="nav nav-pills flex-column">
            <li class="nav-item">
                <a href="#" class="nav-link active">Dashboard</a>
            </li>
            <li class="nav-item">
                <a href="#" class="nav-link">Quản lý đơn đặt sân</a>
            </li>
            <li class="nav-item">
                <a href="#" class="nav-link">Lập hóa đơn</a>
            </li>
            <li class="nav-item">
                <a href="#" class="nav-link">Quản lý sân</a>
            </li>
            <li class="nav-item">
                <a href="#" class="nav-link">Quản lý khách hàng</a>
            </li>
            <li class="nav-item">
                <a href="#" class="nav-link">Thống kê doanh thu</a>
            </li>
        </ul>
    </nav>




<!-- Bootstrap JS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
