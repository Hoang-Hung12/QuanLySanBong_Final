
<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8"%>
<%@include file="/common/taglib.jsp"%>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Admin - Quản lý Sân Bóng</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="style.css">
</head>
<body>
    <style>
        .header {
            background-color: #007bff;
            color: #fff;
            padding: 10px 20px;
        }
        .header .user-info {
            float: right;
        }
    </style>
<header class="header d-flex justify-content-between align-items-center">
    <h4 class="mb-0">Admin Sân Bóng</h4>
    <div class="user-info">
        <span>Xin chào, Admin</span>
        <a href="#" class="btn btn-light btn-sm ms-2">Đăng xuất</a>
    </div>
</header>

<!-- Bootstrap JS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>