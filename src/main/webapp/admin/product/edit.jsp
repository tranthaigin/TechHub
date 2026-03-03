<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>

<!DOCTYPE html>
<html>
    <head>
        <title>Sửa sản phẩm</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/bootstrap.min.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    </head>
    <body>
        <jsp:include page="/user/header.jsp" />
        <div class="container mt-4">
            <h2>Sửa sản phẩm</h2>
            <form action="AdminProductServlet" method="post">
                <input type="hidden" name="action" value="update">
                <input type="hidden" name="id" value="${product.productId}">
                <div class="mb-3">
                    <label>Tên sản phẩm</label>
                    <input type="text" name="name" class="form-control" value="${product.name}" required>
                </div>
                <div class="mb-3">
                    <label>Giá</label>
                    <input type="number" name="price" class="form-control" step="0.01" value="${product.price}" required>
                </div>
                <div class="mb-3">
                    <label>Kho</label>
                    <input type="number" name="stock" class="form-control" value="${product.stock}">
                </div>
                <div class="mb-3">
                    <label>Danh mục</label>
                    <select name="categoryId" class="form-control">
                        <option value="1" ${product.categoryId==1?'selected':''}>Phone</option>
                        <option value="2" ${product.categoryId==2?'selected':''}>Laptop</option>
                        <option value="3" ${product.categoryId==3?'selected':''}>Accessory</option>
                    </select>
                </div>
                <div class="mb-3">
                    <label>Mô tả</label>
                    <textarea name="description" class="form-control">${product.description}</textarea>
                </div>
                <div class="mb-3">
                    <label>Ảnh</label>
                    <input type="text" name="image" class="form-control" value="${product.image}">
                </div>
                <button type="submit" class="btn btn-primary">Cập nhật</button>
                <a href="AdminProductServlet" class="btn btn-secondary">Hủy</a>
            </form>
        </div>
        <script src="${pageContext.request.contextPath}/js/bootstrap.bundle.min.js"></script>
        <script src="${pageContext.request.contextPath}/js/main.js"></script>
    </body>
</html>