<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8"%>
<%@include file="/common/taglib.jsp"%>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0"/>
    <title>Admin - Quản lý Sân Bóng</title>

    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">

    <!-- File CSS riêng -->
    <link rel="stylesheet" href="style.css">
</head>
<body>
<style>
    body {
        min-height: 100vh;
        display: flex;
        flex-direction: column;
    }
    .content {
        flex: 1;
        padding: 20px;
        background-color: #f8f9fa;
    }
    .table td, .table th {
        vertical-align: middle;
    }


    .badge {
        font-size: 0.95rem;
        padding: 0.45em 0.65em;
    }


    .form-select-sm {
        max-width: 180px;
    }


    #toastPlaceholder .toast {
        min-width: 220px;
    }
</style>

    <main class="content">
        <div class="d-flex justify-content-between align-items-center mb-3">
            <h3 class="mb-0">Quản lý Sân</h3>
            <button id="btnRefresh" class="btn btn-outline-primary btn-sm">Làm mới</button>
        </div>

        <div class="table-responsive">
            <table class="table table-hover align-middle" id="fieldsTable">
                <thead class="table-light">
                <tr>
                    <th>#</th>
                    <th>Tên sân</th>
                    <th>Địa chỉ</th>
                    <th>Trạng thái</th>
                    <th>Hành động</th>
                </tr>
                </thead>
                <tbody>
                <c:forEach var="f" items="${fields}" varStatus="i">
                    <tr data-id="${f.maSan}">
                        <td>${i.index + 1}</td>
                        <td>${f.tenSan}</td>
                        <td>${f.diaChi}</td>


                        <td>
            <span class="badge status-badge
                <c:choose>
                    <c:when test='${f.trangThai == "EMPTY"}'>badge-success</c:when>
                    <c:when test='${f.trangThai == "ORDERD"}'>badge-danger</c:when>
                    <c:when test='${f.trangThai == "USING"}'>badge-warning</c:when>
                    <c:otherwise>badge-secondary</c:otherwise>
                </c:choose>
            '>
                ${f.trangThai}
            </span>
        </td>


        <td>
    <span class="badge status-badge
        <c:choose>
            <c:when test='${f.trangThai == "EMPTY"}'>text-bg-success</c:when>
            <c:when test='${f.trangThai == "ORDERD"}'>text-bg-danger</c:when>
            <c:when test='${f.trangThai == "USING"}'>text-bg-warning</c:when>
            <c:otherwise>text-bg-secondary </c:otherwise>
        </c:choose>
    ">
        ${f.trangThai}
    </span>
</td>

<td>
    <select class="form-select form-select-sm status-select">
        <option value="EMPTY"      <c:if test='${f.trangThai == "EMPTY"}'>selected</c:if> >Trống</option>
        <option value="ORDERD"     <c:if test='${f.trangThai == "ORDERD"}'>selected</c:if> >Đã đặt</option>
        <option value="USING"      <c:if test='${f.trangThai == "USING"}'>selected</c:if> >Đang sử dụng</option>
        <option value="Maintenance"<c:if test='${f.trangThai == "Maintenance"}'>selected</c:if> >Bảo trì</option>
    </select>
</td>

                    </tr>
                </c:forEach>
                </tbody>

            </table>
        </div>


        <div id="toastPlaceholder" style="position:fixed; right:20px; bottom:20px; z-index:1050;"></div>
    </main>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>

<script>
    (function() {
        // Mapping trạng thái -> lớp bootstrap badge
        const statusClass = {
            "EMPTY": "badge-success",
            "ORDERD": "badge-danger",
            "USING": "badge-warning",
            "Maintenance": "badge-secondary"
        };

        // Cập nhật badge theo select
        function updateBadge(row, newStatus) {
            const badge = row.querySelector('.status-badge');
            // remove old badge-* classes
            badge.classList.remove('badge-success', 'badge-danger', 'badge-warning', 'badge-secondary');
            // add new one
            const cls = statusClass[newStatus] || 'badge-secondary';
            badge.classList.add(cls);
            badge.textContent = newStatus;
        }

        // Hiển thị toast nhỏ để báo thành công
        function showToast(message, type = 'primary') {
            const id = 'toast' + Date.now();
            const html = `
                    <div id="${id}" class="toast align-items-center text-bg-${type} border-0" role="alert" aria-live="assertive" aria-atomic="true">
                      <div class="d-flex">
                        <div class="toast-body">
                          ${message}
                        </div>
                        <button type="button" class="btn-close btn-close-white me-2 m-auto" data-bs-dismiss="toast" aria-label="Close"></button>
                      </div>
                    </div>`;
            const ph = document.getElementById('toastPlaceholder');
            ph.insertAdjacentHTML('beforeend', html);
            const el = document.getElementById(id);
            const bsToast = new bootstrap.Toast(el, { delay: 3000 });
            bsToast.show();
            // remove DOM after hidden
            el.addEventListener('hidden.bs.toast', () => el.remove());
        }


        document.querySelectorAll('.status-select').forEach(select => {
            select.addEventListener('change', async function() {
                const row = this.closest('tr');
                const id = row.getAttribute('data-id');
                const newStatus = this.value;

                updateBadge(row, newStatus);

                // Optional: gọi API để lưu trạng thái xuống server
                // Thay URL bằng endpoint của bạn
                /*
                try {
                    const res = await fetch('/api/fields/' + id + '/status', {
                        method: 'PUT',
                        headers: {'Content-Type': 'application/json'},
                        body: JSON.stringify({ status: newStatus })
                    });
                    if (!res.ok) throw new Error('Lưu thất bại');
                    showToast('Cập nhật trạng thái thành công', 'success');
                } catch (err) {
                    showToast('Lỗi khi cập nhật: ' + err.message, 'danger');
                    // revert UI nếu cần (lưu giá trị cũ ở closure trước khi thay đổi)
                }
                */
                $.ajax({
                    url:"/api/fields/"+id+"/status",
                    type:"PUT",
                    contentType:"application/json",
                    data:JSON.stringify({status : newStatus}),
                    success:function(res){
                        alert("Cập nhật trạng thái thành công");
                    },
                    error:function(err){
                        alert("Lỗi khi cập nhật: " + err.message);
                    }
                })



                // Hiển thị toast demo (khi chưa gọi API)
                showToast(`Sân #${id} chuyển sang trạng thái "${newStatus}"`, 'success');
            });
        });
        document.getElementById('btnRefresh').addEventListener('click', function() {
            // TODO: fetch lại từ server, hiện tại chỉ demo thông báo
            showToast('Danh sách đã được làm mới (demo).', 'primary');
        });
    })();
</script>
</body>
</html>
