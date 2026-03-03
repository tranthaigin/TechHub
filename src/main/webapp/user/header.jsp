<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt" %>

<nav class="navbar navbar-expand-lg navbar-dark bg-dark" data-context-path="${pageContext.request.contextPath}">
    <div class="container">
        
        <!-- 1. LOGO -->
        <a class="navbar-brand" href="${pageContext.request.contextPath}/ProductServlet">
            <img src="${pageContext.request.contextPath}/images/logo.png" alt="TechHub">
        </a>
        
        <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav" aria-controls="navbarNav" aria-expanded="false" aria-label="Toggle navigation">
            <span class="navbar-toggler-icon"></span>
        </button>
        
        <div class="collapse navbar-collapse" id="navbarNav">
            
            <!-- SỬA 2: Bọc form tìm kiếm vào div wrapper (cho CSS) -->
            <div class="search-form-wrapper mx-auto" style="width: 50%;">
                
                <form class="d-flex" action="${pageContext.request.contextPath}/ProductServlet" method="get">
                    <input type="hidden" name="action" value="search">
                    
                    <!-- SỬA 3: Thêm id và autocomplete="off" -->
                    <input class="form-control me-2" 
                           type="search" 
                           name="keyword" 
                           id="search-keyword-input" 
                           placeholder="Tìm kiếm sản phẩm..." 
                           aria-label="Search" 
                           autocomplete="off">
                           
                    <button class="btn btn-primary" type="submit">Tìm</button>
                </form>
                
                <!-- SỬA 4: Thêm hộp rỗng để chứa gợi ý -->
                <div id="suggestions-box" class="suggestions-box"></div>
            </div>
            
            <!-- 3. NÚT ĐĂNG NHẬP / ĐĂNG KÝ / USER -->
            <div class="d-flex align-items-center">
                
                <%-- Nếu CHƯA đăng nhập --%>
                <c:if test="${sessionScope.userId == null}">
                    <a href="${pageContext.request.contextPath}/auth/login.jsp" class="btn btn-outline-light me-2">Đăng nhập</a>
                    <a href="${pageContext.request.contextPath}/auth/register.jsp" class="btn btn-light">Đăng ký</a>
                </c:if>
                
                <%-- Nếu ĐÃ đăng nhập --%>
                <c:if test="${sessionScope.userId != null}">
                    <span class="navbar-text text-white me-3">
                        Xin chào, ${sessionScope.fullName}
                    </span>
                    
                    <c:choose>
                        <%-- NẾU LÀ ADMIN --%>
                        <c:when test="${sessionScope.userRole == 'admin'}">
                            <a href="${pageContext.request.contextPath}/ProductServlet" class="btn btn-outline-primary me-2">Xem Shop</a>
                            <a href="${pageContext.request.contextPath}/AdminProductServlet" class="btn btn-outline-success me-2">Quản Lý</a>
                            <a href="${pageContext.request.contextPath}/AdminOrderServlet" class="btn btn-outline-info me-2">Đơn hàng</a>
                        </c:when>
                        <%-- NẾU LÀ USER --%>
                        <c:otherwise>
                            <a href="${pageContext.request.contextPath}/OrderServlet?action=list" class="btn btn-outline-light me-2">Đơn hàng</a>
                            <a href="${pageContext.request.contextPath}/CartServlet" class="btn btn-outline-warning me-2">Giỏ hàng</a>
                        </c:otherwise>
                    </c:choose>
                    
                    <%-- Nút Đăng xuất --%>
                    <a href="${pageContext.request.contextPath}/LoginLogoutServlet?action=logout" class="btn btn-danger">Đăng xuất</a>
                </c:if>
                
            </div>
        </div>
    </div>
</nav>

<nav class="navbar navbar-expand-lg navbar-dark bg-danger py-1" style="font-size: 0.9rem;">
    <div class="container">
        <ul class="navbar-nav d-flex flex-row mx-auto">
            <li class="nav-item px-3">
                <a class="nav-link" href="${pageContext.request.contextPath}/ProductServlet?action=category&id=1">Điện thoại</a>
            </li>
            <li class="nav-item px-3">
                <a class="nav-link" href="${pageContext.request.contextPath}/ProductServlet?action=category&id=2">Laptop</a>
            </li>
            <li class="nav-item px-3">
                <a class="nav-link" href="${pageContext.request.contextPath}/ProductServlet?action=category&id=3">Phụ kiện</a>
            </li>
            <li class="nav-item px-3">
                <a class="nav-link" href="${pageContext.request.contextPath}/ProductServlet?action=all">Tất cả sản phẩm</a>
            </li>
        </ul>
    </div>
</nav>
            