/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/JavaScript.js to edit this template
 */
// Chờ cho toàn bộ nội dung trang (DOM) được tải xong
document.addEventListener("DOMContentLoaded", function () {

    // === LOGIC TÌM KIẾM GỢI Ý (LIVE SEARCH) ===

    const searchInput = document.getElementById("search-keyword-input");
    const suggestionsBox = document.getElementById("suggestions-box");

    // Lấy thẻ nav, nơi chúng ta đã lưu contextPath
    const nav = document.querySelector('nav[data-context-path]');

    // 1. Kiểm tra xem tất cả các thành phần cần thiết có tồn tại không
    if (!searchInput || !suggestionsBox || !nav) {
        // Nếu không (ví dụ: ở trang login), thì không làm gì cả
        return;
    }

    // Lấy contextPath từ thuộc tính "data-context-path"
    const contextPath = nav.dataset.contextPath || "";

    // 2. Lắng nghe sự kiện 'keyup' (khi gõ phím)
    searchInput.addEventListener("keyup", function (e) {
        const keyword = e.target.value.trim();

        // 3. Chỉ tìm khi gõ 2 ký tự trở lên
        if (keyword.length < 2) {
            suggestionsBox.style.display = 'none'; // Ẩn hộp
            return;
        }

        // 4. Gọi đến Servlet để lấy gợi ý
        // (ví dụ: /TechHub/ProductServlet?action=suggest&keyword=iph)
        fetch(`${contextPath}/ProductServlet?action=suggest&keyword=${encodeURIComponent(keyword)}`)
                .then(response => {
                    if (!response.ok) {
                        throw new Error('Network response was not ok');
                    }
                    return response.json(); // Phân tích JSON
                })
                .then(data => {
                    // Xóa các gợi ý cũ
                    suggestionsBox.innerHTML = "";

                    if (data && data.length > 0) {
                        // 5. Tạo HTML cho từng gợi ý
                        data.forEach(product => {
                            // Định dạng giá (thêm dấu chấm)
                            const formatter = new Intl.NumberFormat('vi-VN');
                            const price = formatter.format(product.price) + ' VNĐ';

                            // Tạo thẻ <a>
                            const itemLink = document.createElement('a');
                            itemLink.href = `${contextPath}/ProductServlet?action=detail&id=${product.productId}`;
                            itemLink.classList.add('suggestion-item');

                            // Chèn HTML vào thẻ <a>
                            itemLink.innerHTML = `
                            <img src="${contextPath}/uploads/${product.image}" alt="${product.name}">
                            <div class="suggestion-item-info">
                                <span class="suggestion-item-name">${product.name}</span>
                                <span class="suggestion-item-price">${price}</span>
                            </div>
                        `;
                            // Thêm vào hộp gợi ý
                            suggestionsBox.appendChild(itemLink);
                        });
                        suggestionsBox.style.display = 'block'; // Hiển thị hộp
                    } else {
                        // 6. Không có kết quả
                        suggestionsBox.innerHTML = `<div class="suggestion-item-none">
                          <strong>Không tìm thấy</strong> kết quả với từ khóa "<strong style="color: blue;">${keyword}</strong>"

                    </div>
                        <div class="contact-line">
                            ● Kiểm tra <strong>lỗi chính tả</strong> với từ khoá đã nhập.</br> ➫ Liên hệ <strong>Admin</strong> để được hổ trợ: <strong style="color: red;">Zalo: 0979923347 (Trần Thái)</strong>.
                        </div>`;
                        suggestionsBox.style.display = 'block';
                    }
                })
                .catch(error => {
                    console.error("Lỗi khi lấy gợi ý:", error);
                    suggestionsBox.style.display = 'none';
                });
    });

    // 7. Ẩn hộp gợi ý khi nhấn ra ngoài
    document.addEventListener("click", function (event) {
        // Nếu click không nằm trong thanh tìm kiếm VÀ không nằm trong hộp gợi ý
        if (!searchInput.contains(event.target) && !suggestionsBox.contains(event.target)) {
            suggestionsBox.style.display = 'none';
        }
    });
});

