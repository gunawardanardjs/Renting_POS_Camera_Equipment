/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.ijse.dao.custom.impl;

import lk.ijse.dao.custom.UserDao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import lk.ijse.dao.CrudUtil;
import lk.ijse.db.DBConnection;
import lk.ijse.entity.UserEntity;

import static lk.ijse.db.DBConnection.getInstance;

/**
 *
 * @author Jalina Sandaru
 */
public class UserDaoImpl implements UserDao{
    public UserEntity authenticate(String username, String password) throws SQLException, ClassNotFoundException {
        String sql = "SELECT * FROM User WHERE username = ? AND password = ? AND status = 'Active'";
        
        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, username);
            stmt.setString(2, password);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return extractUserFromResultSet(rs);
                }
            }
        }
        return null;
    }

    public boolean save(UserEntity entity) throws Exception {
        return CrudUtil.execute(
            "INSERT INTO User (username, password, full_name, email, role, branch_id, status) VALUES (?, ?, ?, ?, ?, ?, ?)",
            entity.getUserName(),
            entity.getPassword(),
            entity.getFullName(),
            entity.getEmail(),
            entity.getRole(),
            entity.getBranchId() != null ? entity.getBranchId() : null,
            entity.getStatus());
    }

    public boolean update(UserEntity entity) throws Exception {
         return CrudUtil.execute(
            "UPDATE User SET username = ?, full_name = ?, email = ?, role = ?, branch_id = ?, status = ? WHERE user_id = ?",
            entity.getUserName(),
            entity.getFullName(),
            entity.getEmail(),
            entity.getRole(),
            entity.getBranchId() != null ? entity.getBranchId() : null,
            entity.getStatus(),
            entity.getUserId());
    }

    public boolean delete(String id) throws Exception {
        return CrudUtil.execute("DELETE FROM User WHERE user_id = ?", Integer.parseInt(id));
    }

    public UserEntity search(String id) throws Exception {
        ResultSet rs = CrudUtil.execute("SELECT * FROM User WHERE user_id = ?", Integer.parseInt(id));
        if (rs.next()) {
            return extractUserFromResultSet(rs);
        }
        return null;
    }

    public ArrayList<UserEntity> getAll() throws Exception {
        ArrayList<UserEntity> users = new ArrayList<>();
        ResultSet rs = CrudUtil.execute("SELECT * FROM User ORDER BY full_name");
        while (rs.next()) {
            users.add(extractUserFromResultSet(rs));
        }
        return users;
    }

    private UserEntity extractUserFromResultSet(ResultSet rs) throws SQLException {
    UserEntity user = new UserEntity();

    user.setUserId(rs.getString("user_id"));
    user.setUserName(rs.getString("username"));
    user.setPassword(rs.getString("password"));
    user.setFullName(rs.getString("full_name"));
    user.setEmail(rs.getString("email"));
    user.setRole(rs.getString("role"));

    //Integer branchId = rs.getObject("branch_id", Integer.class);
    //user.setBranchId(branchId); // safe for NULL
    user.setBranchId(rs.getString("branch_id"));

    user.setStatus(rs.getString("status"));

    return user;
}
}
