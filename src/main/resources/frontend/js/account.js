$(document).ready(function () {
    loadAccountList();

    function loadAccountList() {
        $.ajax({
            url: 'http://localhost:8987/v1/users',
            method: 'GET',
            headers: {
                'Authorization': 'Basic aHVhbm5ndXllbjE2OjEyMzQ1Njc4OQ=='
            },
            success: function (response) {
                if (response && response.data) {
                    renderTable(response.data);
                    renderPagination(response.meta);
                }
            },
            error: function (xhr, status, error) {
                console.error("Lỗi khi gọi API: ", error);
                alert("Không thể kết nối đến máy chủ!");
            }
        });
    }

    function renderTable(users) {
        const tbody = $('table tbody');
        tbody.empty(); // Xóa các dòng dữ liệu mẫu hiện tại

        users.forEach(user => {
            // Xử lý dữ liệu null để hiển thị đẹp hơn
            const fullName = (user.firstName || user.lastName)
                ? `${user.firstName || ''} ${user.lastName || ''}`.trim()
                : '-';
            const role = user.role || '-';
            const department = user.departmentName || '-';

            const row = `
                <tr>
                    <td><input type="checkbox" value="${user.id}"></td>
                    <td>${user.username}</td>
                    <td>${fullName}</td>
                    <td>${role}</td>
                    <td>${department}</td>
                    <td>
                        <i class="bi bi-pencil-square me-2" 
                           onclick="openUpdateModal(${user.id})" 
                           style="cursor:pointer; color: #ffc107;"></i>
                        <i class="bi bi-trash" 
                           onclick="openDeleteModal(${user.id}, '${user.username}')" 
                           style="cursor:pointer; color: #dc3545;"></i>
                    </td>
                </tr>
            `;
            tbody.append(row);
        });
    }

    function renderPagination(meta) {
        const totalPages = Math.ceil(meta.total / meta.size) || 1;
        const infoText = `${meta.total} record(s) - Page ${meta.page + 1} of ${totalPages}`;
        $('.content .d-flex.justify-content-between span').text(infoText);
    }
});

// Các hàm xử lý sự kiện (Ví dụ)
function openUpdateModal(id) {
    console.log("Edit user ID:", id);
    // Code gọi API lấy chi tiết user rồi show modal update ở đây
    $('#updateAccountModal').modal('show');
}

function openDeleteModal(id, username) {
    $('#deleteMessage').html(`Do you want to delete account: <strong>${username}</strong>?`);
    $('#deleteAccountModal').modal('show');
}