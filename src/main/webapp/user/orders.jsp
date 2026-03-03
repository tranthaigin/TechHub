<%-- 
    Document   : orders
    Created on : Nov 10, 2025, 8:41:50 PM
    Author     : quoct
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt" %>

<!DOCTYPE html>
<html>
<head>
    <title>Đơn hàng của tôi</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/bootstrap.min.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <jsp:include page="header.jsp" />

    <div class="container mt-4">
        
        <!-- NÚT QUAY LẠI NẰM Ở ĐÂY -->
        <div class="d-flex justify-content-between align-items-center mb-3">
            <h2>Đơn hàng của tôi</h2>
            <a href="${pageContext.request.contextPath}/ProductServlet" class="btn btn-outline-secondary">
                Quay lại Shop
            </a>
        </div>
        
        <c:if test="${empty orders}">
            <div class="alert alert-info">Bạn chưa có đơn hàng nào.</div>
        </c:if>
        
        <c:if test="${not empty orders}">
            <div class="table-responsive">
                <table class="table table-bordered table-hover align-middle">
                    <thead class="table-dark">
                        <tr>
                            <th>Mã ĐH</th>
                            <th>Ngày đặt</th>
                            <th>Tổng tiền</th>
                            <th>Trạng thái</th>
                            <th class="text-center">Hành động</th>
                        </tr>
                    </thead>
                    <tbody>
                    <c:forEach var="o" items="${orders}">
                        <tr>
                            <td>${o.orderId}</td>
                            <td><fmt:formatDate value="${o.orderDate}" pattern="HH:mm dd/MM/yyyy" /></td>
                            <td><fmt:formatNumber value="${o.totalAmount}" type="number" groupingUsed="true" maxFractionDigits="0" /> đ</td>
                            <td>
                                <c:choose>
                                    <c:when test="${o.status == 'Đã hủy' || o.status == 'Đã hoàn tiền' || o.status.contains('Đã hủy')}">
                                        <span class="badge bg-danger">${o.status}</span>
                                    </c:when>
                                    <c:when test="${o.status == 'Đã giao'}">
                                        <span class="badge bg-success">${o.status}</span>
                                    </c:when>
                                    <c:otherwise>
                                        <span class="badge bg-warning text-dark">${o.status}</span>
                                    </c:otherwise>
                                </c:choose>
                            </td>
                            <td class="text-center">
                                <!-- SỬA LỖI NÚT "XEM" -->
                                <a href="OrderServlet?action=viewDetail&id=${o.orderId}" class="btn btn-primary btn-sm">Xem</a>
                                
                                <!-- THÊM NÚT "HỦY ĐƠN" -->
                                <c:if test="${o.status == 'Chờ xác nhận' || o.status == 'Đã thanh toán (Chờ xác nhận)'}">
                                    <button type="button" class="btn btn-danger btn-sm" 
                                            data-bs-toggle="modal" 
                                            data-bs-target="#cancelOrderModal"
                                            onclick="prepareCancelModal(${o.orderId})">
                                        Hủy đơn
                                    </button>
                                </c:if>
                            </td>
                        </tr>
                    </c:forEach>
                    </tbody>
                </table>
            </div>
        </c:if>
    </div>

    <!-- MODAL HỦY ĐƠN (Popup) -->
    <div class="modal fade" id="cancelOrderModal" tabindex="-1" aria-labelledby="cancelModalLabel" aria-hidden="true">
        <div class="modal-dialog">
            <div class="modal-content">
                <div class="modal-header">
                    <h5 class="modal-title" id="cancelModalLabel">Lý do hủy đơn hàng</h5>
                    <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                </div>
                <form id="cancelForm" action="OrderServlet" method="post" onsubmit="return handleCancelSubmit(event)">
                    <div class="modal-body">
                        <input type="hidden" name="action" value="cancelOrder">
                        <input type="hidden" name="orderId" id="modalOrderId">
                        
                        <div class="form-check">
                            <input class="form-check-input" type="radio" name="cancelReason" id="reason1" value="Tôi muốn đổi địa chỉ khác" required>
                            <label class="form-check-label" for="reason1">
                                Tôi muốn đổi địa chỉ khác
                            </label>
                        </div>
                        <div class="form-check">
                            <input class="form-check-input" type="radio" name="cancelReason" id="reason2" value="Tôi tìm được sản phẩm với giá ưu đãi hơn">
                            <label class="form-check-label" for="reason2">
                                Tôi tìm được sản phẩm với giá ưu đãi hơn
                            </label>
                        </div>
                        <div class="form-check">
                            <input class="form-check-input" type="radio" name="cancelReason" id="reason3" value="Tôi không còn nhu cầu mua sản phẩm này nữa">
                            <label class="form-check-label" for="reason3">
                                Tôi không còn nhu cầu mua sản phẩm này nữa
                            </label>
                        </div>
                        <div class="form-check">
                            <input class="form-check-input" type="radio" name="cancelReason" id="reasonOther" value="Khác">
                            <label class="form-check-label" for="reasonOther">
                                Khác (Vui lòng nhập lý do)
                            </label>
                        </div>
                        <textarea class="form-control mt-2" id="otherReasonText" name="otherReasonText" rows="3" style="display:none;" placeholder="Nhập lý do của bạn"></textarea>
                    </div>
                    <div class="modal-footer">
                        <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Đóng</button>
                        <button type="submit" class="btn btn-danger">Xác nhận hủy</button>
                    </div>
                </form>
            </div>
        </div>
    </div>


    <jsp:include page="footer.jsp" />
    <script src="${pageContext.request.contextPath}/js/bootstrap.bundle.min.js"></script>
    <script src="${pageContext.request.contextPath}/js/main.js"></script>
    
    <!-- JavaScript cho Modal -->
    <script>
        // Gán orderId cho modal
        function prepareCancelModal(orderId) {
            document.getElementById('modalOrderId').value = orderId;
        }

        // Ẩn/hiện ô nhập lý do "Khác"
        const reasonRadios = document.querySelectorAll('input[name="cancelReason"]');
        const otherReasonText = document.getElementById('otherReasonText');
        
        reasonRadios.forEach(radio => {
            radio.addEventListener('change', function() {
                if (this.id === 'reasonOther') {
                    otherReasonText.style.display = 'block';
                    otherReasonText.required = true;
                } else {
                    otherReasonText.style.display = 'none';
                    otherReasonText.required = false;
                }
            });
        });

        // Xử lý logic khi submit form
        function handleCancelSubmit(event) {
            const form = event.target;
            const selectedReasonRadio = form.querySelector('input[name="cancelReason"]:checked');
            
            // Kiểm tra xem đã chọn lý do chưa
            if (!selectedReasonRadio) {
                 alert('Vui lòng chọn lý do hủy đơn.'); // Thay thế alert bằng modal tùy chỉnh nếu muốn
                 event.preventDefault(); // Ngăn submit
                 return false;
            }
            
            const selectedReason = selectedReasonRadio.value;
            
            // 1. Xử lý trường hợp "Đổi địa chỉ"
            if (selectedReason === 'Tôi muốn đổi địa chỉ khác') {
                event.preventDefault(); // Ngăn form submit
                const orderId = document.getElementById('modalOrderId').value;
                // Chuyển hướng đến trang sửa địa chỉ
                window.location.href = 'OrderServlet?action=editAddress&id=' + orderId;
                return false;
            }
            
            // 2. Xử lý trường hợp "Khác"
            if (selectedReason === 'Khác') {
                const otherText = otherReasonText.value.trim();
                if (otherText === '') {
                    alert('Vui lòng nhập lý do hủy đơn!'); // Thay thế alert bằng modal tùy chỉnh nếu muốn
                    event.preventDefault(); // Ngăn form submit
                    return false;
                }
                
                // Gán lý do "Khác" vào một trường ẩn để servlet xử lý
                // (Vì "cancelReason" đang có value="Khác")
                let hiddenInput = form.querySelector('input[name="finalCancelReason"]');
                if (!hiddenInput) {
                    hiddenInput = document.createElement('input');
                    hiddenInput.type = 'hidden';
                    hiddenInput.name = 'finalCancelReason';
                    form.appendChild(hiddenInput);
                }
                hiddenInput.value = otherText;
            }
            
            // Nếu là lý do 2 hoặc 3 (hoặc 4 đã hợp lệ), cho phép submit
            return true;
        }
    </script>
</body>
</html>