package DAO;

import Models.User;
import Utils.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserDAO {

    // Lấy user theo phone và password (login)
    public User getUserByPhoneAndPassword(String phone, String password) {
        String sql = "SELECT * FROM Users WHERE phone=? AND password=?";
        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, phone);
            ps.setString(2, password);
            try(ResultSet rs = ps.executeQuery()) {
                if(rs.next()) {
                    User u = new User();
                    u.setUserId(rs.getInt("userId"));
                    u.setFullName(rs.getString("fullName"));
                    u.setPhone(rs.getString("phone"));
                    u.setPassword(rs.getString("password"));
                    u.setRole(rs.getString("role"));
                    return u;
                }
            }
        } catch(SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // Thêm user (register)
    public void addUser(User u) {
        String sql = "INSERT INTO Users(fullName, phone, password, role) VALUES(?,?,?,?)";
        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, u.getFullName());
            ps.setString(2, u.getPhone());
            ps.setString(3, u.getPassword());
            ps.setString(4, u.getRole());
            ps.executeUpdate();
        } catch(SQLException e) {
            e.printStackTrace();
        }
    }

    // Kiểm tra phone đã tồn tại
    public boolean phoneExists(String phone) {
        String sql = "SELECT 1 FROM Users WHERE phone=?";
        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, phone);
            try(ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch(SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    // Lấy danh sách tất cả user (cho admin)
    public List<User> getAllUsers() {
        List<User> list = new ArrayList<>();
        String sql = "SELECT * FROM Users";
        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {
            while(rs.next()) {
                User u = new User();
                u.setUserId(rs.getInt("userId"));
                u.setFullName(rs.getString("fullName"));
                u.setPhone(rs.getString("phone"));
                u.setPassword(rs.getString("password")); // Cẩn thận: không nên lấy mật khẩu, nhưng theo code servlet thì cần
                u.setRole(rs.getString("role"));
                list.add(u);
            }
        } catch(SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // Lấy user theo ID (cho admin sửa)
    public User getUserById(int id) {
        String sql = "SELECT * FROM Users WHERE userId=?";
        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try(ResultSet rs = ps.executeQuery()) {
                if(rs.next()) {
                    User u = new User();
                    u.setUserId(rs.getInt("userId"));
                    u.setFullName(rs.getString("fullName"));
                    u.setPhone(rs.getString("phone"));
                    u.setPassword(rs.getString("password"));
                    u.setRole(rs.getString("role"));
                    return u;
                }
            }
        } catch(SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // Cập nhật thông tin user (cho admin)
    public void updateUser(User u) {
        String sql = "UPDATE Users SET fullName=?, phone=?, password=?, role=? WHERE userId=?";
        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, u.getFullName());
            ps.setString(2, u.getPhone());
            ps.setString(3, u.getPassword());
            ps.setString(4, u.getRole());
            ps.setInt(5, u.getUserId());
            ps.executeUpdate();
        } catch(SQLException e) {
            e.printStackTrace();
        }
    }

    // Xóa user (cho admin)
    public void deleteUser(int id) {
        String sql = "DELETE FROM Users WHERE userId=?";
        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch(SQLException e) {
            e.printStackTrace();
        }
    }
}
