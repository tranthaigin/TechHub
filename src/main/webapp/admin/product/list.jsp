<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt" %>


<!DOCTYPE html>
<html>
    <head>
        <title>Quản lý Sản phẩm</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/bootstrap.min.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    </head>
    <body>

        <%-- Gọi Navbar --%>
        <jsp:include page="/user/header.jsp" />

        <div class="container mt-4">

            <div class="row mb-3 align-items-center">
                <div class="col-md-4">
                    <h2>Quản lý Sản phẩm</h2>
                </div>

                <%-- THANH TÌM KIẾM SẢN PHẨM (ADMIN) --%>
                <div class="col-md-4">
                    <form action="AdminProductServlet" method="get" class="d-flex">
                        <input type="hidden" name="action" value="list">
                        <input class="form-control me-2" type="search" name="keyword" 
                               placeholder="Tìm tên sản phẩm..." aria-label="Search"
                               value="${searchKeyword}"> <%-- Giữ lại từ khóa cũ --%>
                        <button class="btn btn-outline-secondary" type="submit">Tìm</button>
                    </form>
                </div>

                <div class="col-md-4 text-end">
                    <a href="AdminProductServlet?action=add" class="btn btn-success">
                        <i class="bi bi-plus-circle"></i> Thêm sản phẩm
                    </a>

                    <a href="${pageContext.request.contextPath}/ProductServlet" class="btn btn-outline-secondary">
                        Quay lại Shop
                    </a>
                </div>
            </div>

            <%-- CÁC TAB DANH MỤC --%>
            <ul class="nav nav-tabs mb-3">
                <li class="nav-item">
                    <a class="nav-link ${empty currentCategoryId && empty searchKeyword ? 'active' : ''}" href="AdminProductServlet">Tất cả</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link ${currentCategoryId == 1 ? 'active' : ''}" href="AdminProductServlet?categoryId=1">Điện thoại</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link ${currentCategoryId == 2 ? 'active' : ''}" href="AdminProductServlet?categoryId=2">Laptop</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link ${currentCategoryId == 3 ? 'active' : ''}" href="AdminProductServlet?categoryId=3">Phụ kiện</a>
                </li>
            </ul>

            <%-- HIỂN THỊ KẾT QUẢ TÌM KIẾM --%>
            <c:if test="${not empty searchKeyword}">
                <div class="alert alert-info py-2">
                    Kết quả tìm kiếm cho: <strong>${searchKeyword}</strong> 
                    <a href="AdminProductServlet" class="float-end text-decoration-none">Xóa tìm kiếm</a>
                </div>
            </c:if>

            <%-- BẢNG DỮ LIỆU --%>
            <div class="table-responsive">
                <table class="table table-bordered table-striped table-hover align-middle">
                    <thead class="table-dark">
                        <tr>
                            <th>ID</th>
                            <th>Tên sản phẩm</th>
                            <th>Ảnh</th>
                            <th>Giá</th>
                            <th>Kho</th>
                            <th>Danh mục</th>
                            <th>Hành động</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="p" items="${products}">
                            <tr>
                                <td>${p.productId}</td>
                                <td>${p.name}</td>
                                <td>
                                    <c:if test="${not empty p.image}">
                                        <img src="${pageContext.request.contextPath}/uploads/${p.image}" 
                                             style="width: 60px; height: 60px; object-fit: contain;" 
                                             class="img-thumbnail">
                                    </c:if>
                                </td>
                                <td class="fw-bold text-danger">
                                    <fmt:formatNumber value="${p.price}" type="number" groupingUsed="true" maxFractionDigits="0" /> ₫
                                </td>
                                <td>
                                    <span class="badge ${p.stock > 0 ? 'bg-success' : 'bg-danger'}">
                                        ${p.stock}
                                    </span>
                                </td>
                                <td>
                                    <c:choose>
                                        <c:when test="${p.categoryId == 1}">Điện thoại</c:when>
                                        <c:when test="${p.categoryId == 2}">Laptop</c:when>
                                        <c:when test="${p.categoryId == 3}">Phụ kiện</c:when>
                                        <c:otherwise>Khác</c:otherwise>
                                    </c:choose>
                                </td>
                                <td>
                                    <a href="AdminProductServlet?action=edit&id=${p.productId}" class="btn btn-primary btn-sm me-1">Sửa</a>
                                    <a href="AdminProductServlet?action=delete&id=${p.productId}" class="btn btn-danger btn-sm"
                                       onclick="return confirm('Bạn có chắc chắn muốn xóa sản phẩm này?')">Xóa</a>
                                </td>
                            </tr>
                        </c:forEach>

                        <c:if test="${empty products}">
                            <tr>
                                <td colspan="7" class="text-center text-muted py-4">
                                    Không tìm thấy sản phẩm nào.
                                </td>
                            </tr>
                        </c:if>
                    </tbody>
                </table>
            </div>
        </div>

        <script src="${pageContext.request.contextPath}/js/bootstrap.bundle.min.js"></script>
        <script src="${pageContext.request.contextPath}/js/main.js"></script>
    </body>
</html>