package DAO;

import Models.Product;
import Utils.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductDAO {

    // Lấy danh sách tất cả sản phẩm
    public List<Product> getAllProducts() {
        List<Product> list = new ArrayList<>();
        String sql = "SELECT * FROM Product";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Product p = new Product();
                p.setProductId(rs.getInt("id"));
                p.setName(rs.getString("name"));
                p.setPrice(rs.getDouble("price"));
                p.setStock(rs.getInt("stock"));
                p.setCategoryId(rs.getInt("categoryId"));
                p.setDescription(rs.getString("description"));
                p.setImage(rs.getString("image"));
                list.add(p);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // Lấy sản phẩm theo ID
    public Product getProductById(int id) {
        String sql = "SELECT * FROM Product WHERE id=?";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Product p = new Product();
                    p.setProductId(rs.getInt("id"));
                    p.setName(rs.getString("name"));
                    p.setPrice(rs.getDouble("price"));
                    p.setStock(rs.getInt("stock"));
                    p.setCategoryId(rs.getInt("categoryId"));
                    p.setDescription(rs.getString("description"));
                    p.setImage(rs.getString("image"));
                    return p;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // Thêm sản phẩm
    public void addProduct(Product p) {
        String sql = "INSERT INTO Product(name, price, stock, categoryId, description, image) VALUES(?,?,?,?,?,?)";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, p.getName());
            ps.setDouble(2, p.getPrice());
            ps.setInt(3, p.getStock());
            ps.setInt(4, p.getCategoryId());
            ps.setString(5, p.getDescription());
            ps.setString(6, p.getImage());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Cập nhật sản phẩm
    public void updateProduct(Product p) {
        String sql = "UPDATE Product SET name=?, price=?, stock=?, categoryId=?, description=?, image=? WHERE id=?";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, p.getName());
            ps.setDouble(2, p.getPrice());
            ps.setInt(3, p.getStock());
            ps.setInt(4, p.getCategoryId());
            ps.setString(5, p.getDescription());
            ps.setString(6, p.getImage());
            ps.setInt(7, p.getProductId());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Xóa sản phẩm
    public void deleteProduct(int id) {
        String sql = "DELETE FROM Product WHERE id=?";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Product> searchProductsByName(String keyword) {
        List<Product> list = new ArrayList<>();
        // Dùng LIKE '%keyword%' để tìm kiếm gần đúng
        String sql = "SELECT * FROM Product WHERE name LIKE ?";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, "%" + keyword + "%"); // Thêm dấu %

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Product p = new Product();
                    p.setProductId(rs.getInt("id"));
                    p.setName(rs.getString("name"));
                    p.setPrice(rs.getDouble("price"));
                    p.setStock(rs.getInt("stock"));
                    p.setCategoryId(rs.getInt("categoryId"));
                    p.setDescription(rs.getString("description"));
                    p.setImage(rs.getString("image"));
                    list.add(p);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

//    public List<Product> getProductsByCategoryId(int categoryId) {
//        List<Product> list = new ArrayList<>();
//        String sql = "SELECT * FROM Product WHERE categoryId = ?";
//
//        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
//
//            ps.setInt(1, categoryId); // Gán categoryId vào câu lệnh SQL
//
//            try (ResultSet rs = ps.executeQuery()) {
//                while (rs.next()) {
//                    Product p = new Product();
//                    p.setProductId(rs.getInt("id"));
//                    p.setName(rs.getString("name"));
//                    p.setPrice(rs.getDouble("price"));
//                    p.setStock(rs.getInt("stock"));
//                    p.setCategoryId(rs.getInt("categoryId"));
//                    p.setDescription(rs.getString("description"));
//                    p.setImage(rs.getString("image"));
//                    list.add(p);
//                }
//            }
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//        return list;
//    }

    public List<Product> getHotProducts() {
        List<Product> list = new ArrayList<>();
        String sql = "SELECT * FROM Product WHERE isHot = 1";

        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Product p = new Product();
                p.setProductId(rs.getInt("id"));
                p.setName(rs.getString("name"));
                p.setPrice(rs.getDouble("price"));
                p.setStock(rs.getInt("stock"));
                p.setCategoryId(rs.getInt("categoryId"));
                p.setDescription(rs.getString("description"));
                p.setImage(rs.getString("image"));
                list.add(p);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
    
    public List<Product> getProductsByBrandAndCategory(String brandName, int categoryId) {
        List<Product> list = new ArrayList<>();
        // Dùng LIKE để tìm tất cả sản phẩm có tên chứa brandName
        String sql = "SELECT * FROM Product WHERE name LIKE ? AND categoryId = ?";

        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, "%" + brandName + "%");
            ps.setInt(2, categoryId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Product p = new Product();
                    p.setProductId(rs.getInt("id"));
                    p.setName(rs.getString("name"));
                    p.setPrice(rs.getDouble("price"));
                    p.setStock(rs.getInt("stock"));
                    p.setCategoryId(rs.getInt("categoryId"));
                    p.setDescription(rs.getString("description"));
                    p.setImage(rs.getString("image"));
                    list.add(p);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    /**
     * Lấy các sản phẩm "Khác" trong cùng một danh mục (không thuộc các thương
     * hiệu đã biết)
     */
    public List<Product> getOtherProductsByCategory(int categoryId, String[] knownBrands) {
        List<Product> list = new ArrayList<>();

        // Xây dựng câu lệnh SQL "NOT LIKE" động
        StringBuilder sql = new StringBuilder("SELECT * FROM Product WHERE categoryId = ?");
        for (String brand : knownBrands) {
            sql.append(" AND name NOT LIKE ?");
        }

        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql.toString())) {

            ps.setInt(1, categoryId);
            int paramIndex = 2;
            for (String brand : knownBrands) {
                ps.setString(paramIndex++, "%" + brand + "%");
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Product p = new Product();
                    p.setProductId(rs.getInt("id"));
                    p.setName(rs.getString("name"));
                    p.setPrice(rs.getDouble("price"));
                    p.setStock(rs.getInt("stock"));
                    p.setCategoryId(rs.getInt("categoryId"));
                    p.setDescription(rs.getString("description"));
                    p.setImage(rs.getString("image"));
                    list.add(p);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
     public List<Product> getProductsByCategoryId(int categoryId) {
        List<Product> list = new ArrayList<>();
        String sql = "SELECT * FROM Product WHERE categoryId = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, categoryId);
            
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Product p = new Product();
                    p.setProductId(rs.getInt("id"));
                    p.setName(rs.getString("name"));
                    p.setPrice(rs.getDouble("price"));
                    p.setStock(rs.getInt("stock"));
                    p.setCategoryId(rs.getInt("categoryId"));
                    p.setDescription(rs.getString("description"));
                    p.setImage(rs.getString("image"));
                    // Nếu bạn có cột isHot trong Model Product thì thêm dòng này:
                    // p.setHot(rs.getBoolean("isHot"));
                    list.add(p);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
