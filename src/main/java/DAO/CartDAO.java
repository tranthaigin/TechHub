package DAO;

// THÊM IMPORT NÀY
import Models.Product; 
import Models.Cart;
import Models.CartItem;
import Utils.DBConnection;
import Utils.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CartDAO {
    // Lấy cart theo userId
    public Cart getCartByUserId(int userId) {
        String sql = "SELECT * FROM Cart WHERE userId=?";
        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            try(ResultSet rs = ps.executeQuery()) {
                if(rs.next()) {
                    Cart cart = new Cart();
                    cart.setId(rs.getInt("id"));
                    cart.setUserId(rs.getInt("userId"));
                    return cart;
                }
            }
        } catch(SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // Thêm cart mới
    public int addCart(int userId) {
        String sql = "INSERT INTO Cart(userId) VALUES(?)";
        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, userId);
            ps.executeUpdate();
            try(ResultSet rs = ps.getGeneratedKeys()) {
                if(rs.next()) return rs.getInt(1);
            }
        } catch(SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    // Thêm sản phẩm vào cart
    public void addCartItem(CartItem item) {
        String sql = "INSERT INTO CartItem(cartId, productId, quantity, selected) VALUES(?,?,?,?)";
        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, item.getCartId());
            ps.setInt(2, item.getProductId());
            ps.setInt(3, item.getQuantity());
            ps.setBoolean(4, item.isSelected());
            ps.executeUpdate();
        } catch(SQLException e) {
            e.printStackTrace();
        }
    }

    // Cập nhật số lượng cart item
    public void updateCartItem(int cartItemId, int quantity) {
        String sql = "UPDATE CartItem SET quantity=? WHERE id=?";
        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, quantity);
            ps.setInt(2, cartItemId);
            ps.executeUpdate();
        } catch(SQLException e) {
            e.printStackTrace();
        }
    }

    // Xóa sản phẩm trong cart
    public void removeCartItem(int cartItemId) {
        String sql = "DELETE FROM CartItem WHERE id=?";
        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, cartItemId);
            ps.executeUpdate();
        } catch(SQLException e) {
            e.printStackTrace();
        }
    }

    // Lấy danh sách CartItem theo cartId (SỬA LẠI HÀM NÀY)
    public List<CartItem> getCartItems(int cartId) {
        List<CartItem> list = new ArrayList<>();
        
        // SỬA SQL: JOIN với bảng Product để lấy thông tin sản phẩm
        String sql = "SELECT ci.*, p.name, p.price, p.image " +
                     "FROM CartItem ci " +
                     "JOIN Product p ON ci.productId = p.id " +
                     "WHERE ci.cartId = ?";
                     
        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, cartId);
            try(ResultSet rs = ps.executeQuery()) {
                while(rs.next()) {
                    // 1. Lấy thông tin CartItem
                    CartItem item = new CartItem();
                    item.setId(rs.getInt("id"));
                    item.setCartId(rs.getInt("cartId"));
                    item.setProductId(rs.getInt("productId"));
                    item.setQuantity(rs.getInt("quantity"));
                    item.setSelected(rs.getBoolean("selected"));
                    
                    // 2. Lấy thông tin Product (từ JOIN)
                    Product p = new Product();
                    p.setProductId(rs.getInt("productId"));
                    p.setName(rs.getString("name"));
                    p.setPrice(rs.getDouble("price"));
                    p.setImage(rs.getString("image"));
                    
                    // 3. Gán Product vào CartItem
                    item.setProduct(p);
                    
                    list.add(item);
                }
            }
        } catch(SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
    
    // Lấy CartItem theo cartId và productId (để kiểm tra tồn tại)
    public CartItem getCartItemByProduct(int cartId, int productId) {
        String sql = "SELECT * FROM CartItem WHERE cartId=? AND productId=?";
        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, cartId);
            ps.setInt(2, productId);
            try(ResultSet rs = ps.executeQuery()) {
                if(rs.next()) {
                    CartItem item = new CartItem();
                    item.setId(rs.getInt("id"));
                    item.setCartId(rs.getInt("cartId"));
                    item.setProductId(rs.getInt("productId"));
                    item.setQuantity(rs.getInt("quantity"));
                    item.setSelected(rs.getBoolean("selected"));
                    return item;
                }
            }
        } catch(SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}