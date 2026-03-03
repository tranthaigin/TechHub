<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>

<!DOCTYPE html>
<html>
    <head>
        <title>Thêm sản phẩm</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/bootstrap.min.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    </head>
    <body>
        <jsp:include page="/user/header.jsp" />
        <div class="container mt-4">
            <h2>Thêm sản phẩm mới</h2>
            <form action="AdminProductServlet" method="post">
                <input type="hidden" name="action" value="insert">
                <div class="mb-3">
                    <label>Tên sản phẩm</label>
                    <input type="text" name="name" class="form-control" required>
                </div>
                <div class="mb-3">
                    <label>Giá</label>
                    <input type="number" name="price" class="form-control" step="0.01" required>
                </div>
                <div class="mb-3">
                    <label>Kho</label>
                    <input type="number" name="stock" class="form-control" value="100">
                </div>
                <div class="mb-3">
                    <label>Danh mục</label>
                    <select name="categoryId" class="form-control">
                        <option value="1">Phone</option>
                        <option value="2">Laptop</option>
                        <option value="3">Accessory</option>
                    </select>
                </div>
                <div class="mb-3">
                    <label>Mô tả</label>
                    <textarea name="description" class="form-control"></textarea>
                </div>
                <div class="mb-3">
                    <label>Ảnh</label>
                    <input type="text" name="image" class="form-control" placeholder="Tên file ảnh trong uploads/">
                </div>
                <button type="submit" class="btn btn-success">Thêm sản phẩm</button>
                <a href="AdminProductServlet" class="btn btn-secondary">Hủy</a>
            </form>
        </div>
        <script src="${pageContext.request.contextPath}/js/bootstrap.bundle.min.js"></script>
        <script src="${pageContext.request.contextPath}/js/main.js"></script>
    </body>
</html>