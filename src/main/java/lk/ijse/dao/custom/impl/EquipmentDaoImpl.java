/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.ijse.dao.custom.impl;

import lk.ijse.dao.custom.EquipmentDao;
import lk.ijse.entity.EquipmentEntity;
import java.util.ArrayList;
import lk.ijse.dao.CrudUtil;
import java.sql.ResultSet;

/**
 *
 * @author Jalina Sandaru
 */
public class EquipmentDaoImpl implements EquipmentDao{

    @Override
    public boolean save(EquipmentEntity entity) throws Exception {
        return CrudUtil.executeUpdate(
            "INSERT INTO Equipment (equipment_id, equipment_code, category_id, branch_id, brand, model, purchase_year, daily_base_price, security_deposit, status) VALUES (?,?,?,?,?,?,?,?,?,?)",
            entity.getId(),
            entity.getCode(),
            entity.getCategory(),
            entity.getBranch(),
            entity.getBrand(),
            entity.getModel(),
            entity.getYear(),
            entity.getDailyPrice(),
            entity.getDeposit(),
            entity.getStatus()
        );
    }

    @Override
    public boolean update(EquipmentEntity entity) throws Exception {
        return CrudUtil.executeUpdate(
            "UPDATE Equipment SET equipment_code=?, category_id=?, branch_id=?, brand=?, model=?, purchase_year=?, daily_base_price=?, security_deposit=?, status=? WHERE equipment_id=?",
            entity.getCode(),
            entity.getCategory(),
            entity.getBranch(),
            entity.getBrand(),
            entity.getModel(),
            entity.getYear(),
            entity.getDailyPrice(),
            entity.getDeposit(),
            entity.getStatus(),
            entity.getId()
        );
    }

    @Override
    public boolean delete(String id) throws Exception {
                return CrudUtil.executeUpdate("DELETE FROM Equipment WHERE equipment_id=?", id);
    }

    @Override
    public EquipmentEntity search(String id) throws Exception {
        ResultSet rs = CrudUtil.executeQuery("SELECT * FROM Equipment WHERE equipment_id=?", id);
        if (rs.next()) {
            return new EquipmentEntity(
                rs.getString("equipment_id"),
                rs.getString("equipment_code"),
                rs.getString("category_id"),
                rs.getString("branch_id"),
                rs.getString("brand"),
                rs.getString("model"),
                rs.getInt("purchase_year"),
                rs.getDouble("daily_base_price"),
                rs.getDouble("security_deposit"),
                rs.getString("status")
            );
        }
        return null;
    }

    @Override
    public ArrayList<EquipmentEntity> getAll() throws Exception {
        ResultSet rs = CrudUtil.executeQuery("SELECT * FROM Equipment ORDER BY equipment_id ASC");
        ArrayList<EquipmentEntity> equipmentList = new ArrayList<>();
        while (rs.next()) {
            EquipmentEntity equipment = new EquipmentEntity(
                rs.getString("equipment_id"),
                rs.getString("equipment_code"),
                rs.getString("category_id"),
                rs.getString("branch_id"),
                rs.getString("brand"),
                rs.getString("model"),
                rs.getInt("purchase_year"),
                rs.getDouble("daily_base_price"),
                rs.getDouble("security_deposit"),
                rs.getString("status")
            );
            equipmentList.add(equipment);
        }
        return equipmentList;
    }
    
}
