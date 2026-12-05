/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.ijse.dao.custom.impl;

import lk.ijse.dao.custom.CategoryDao;
import lk.ijse.entity.CategoryEntity;
import java.util.ArrayList;
import lk.ijse.dao.CrudUtil;
import java.sql.ResultSet;

/**
 *
 * @author Jalina Sandaru
 */
public class CategoryDaoImpl implements CategoryDao{

    @Override
    public boolean save(CategoryEntity entity) throws Exception {
        return CrudUtil.executeUpdate(
            "INSERT INTO Category (category_id, category_name, description, base_price_factor, weekend_multiplier, late_fee_per_day, status) VALUES (?,?,?,?,?,?,?)",
            entity.getCategoryId(),
            entity.getCategoryName(),
            entity.getDescription(),
            entity.getBasePriceFactor(),
            entity.getWeekendMultiplier(),
            entity.getLateFeePerDay(),
            entity.getStatus()
        );
    }

    @Override
    public boolean update(CategoryEntity entity) throws Exception {
        return CrudUtil.executeUpdate(
            "UPDATE Category SET category_name=?, description=?, base_price_factor=?, weekend_multiplier=?, late_fee_per_day=?, status=? WHERE category_id=?",
            entity.getCategoryName(),
            entity.getDescription(),
            entity.getBasePriceFactor(),
            entity.getWeekendMultiplier(),
            entity.getLateFeePerDay(),
            entity.getStatus(),
            entity.getCategoryId()
        );
    }

    @Override
    public boolean delete(String id) throws Exception {
        return CrudUtil.executeUpdate("UPDATE Category SET status='Inactive' WHERE category_id=?", id);
    }

    @Override
    public CategoryEntity search(String id) throws Exception {
        ResultSet rs = CrudUtil.executeQuery("SELECT * FROM Category WHERE category_id=?", id);
        if (rs.next()) {
            return new CategoryEntity(
                rs.getString("category_id"),
                rs.getString("category_name"),
                rs.getString("description"),
                rs.getDouble("base_price_factor"),
                rs.getDouble("weekend_multiplier"),
                rs.getDouble("late_fee_per_day"),
                rs.getString("status")
            );
        }
        return null;
    }

    @Override
    public ArrayList<CategoryEntity> getAll() throws Exception {
        ResultSet rs = CrudUtil.executeQuery("SELECT * FROM Category ORDER BY category_id ASC");
        ArrayList<CategoryEntity> list = new ArrayList<>();
        while (rs.next()) {
            list.add(new CategoryEntity(
                rs.getString("category_id"),
                rs.getString("category_name"),
                rs.getString("description"),
                rs.getDouble("base_price_factor"),
                rs.getDouble("weekend_multiplier"),
                rs.getDouble("late_fee_per_day"),
                rs.getString("status")
            ));
        }
        return list;
    }
    
}
