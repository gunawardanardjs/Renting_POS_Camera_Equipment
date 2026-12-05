/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.ijse.dao.custom.impl;

import lk.ijse.dao.CrudUtil;
import lk.ijse.dao.custom.BranchDao;
import lk.ijse.entity.BranchEntity;
import java.sql.ResultSet;
import java.util.ArrayList;

/**
 *
 * @author Jalina Sandaru
 */
public class BranchDaoImpl implements BranchDao {


    @Override
    public boolean save(BranchEntity entity) throws Exception {
        return CrudUtil.executeUpdate(
            "INSERT INTO Branch (branch_id, branch_name, address, contact_no, status) VALUES (?,?,?,?,?)",
            entity.getId(),
            entity.getName(),
            entity.getAddress(),
            entity.getContact(),
            entity.getStatus()
            
        );
    }

    @Override
    public boolean update(BranchEntity entity) throws Exception {
        return CrudUtil.executeUpdate(
            "UPDATE Category SET branch_id=?, branch_name=?, address=?, contact_no=?, status=?",
            entity.getId(),
            entity.getName(),
            entity.getAddress(),
            entity.getContact(),
            entity.getStatus()
        );
    }

    @Override
    public boolean delete(String s) throws Exception {
        return CrudUtil.executeUpdate("UPDATE Branch SET status='Inactive' WHERE category_id=?", s);
    }

    @Override
    public BranchEntity search(String s) throws Exception {
        ResultSet rs = CrudUtil.executeQuery("SELECT * FROM Branch WHERE category_id=?", s);
        if (rs.next()) {
            return new BranchEntity(
                rs.getString("branch_id"),
                rs.getString("branch_name"),
                rs.getString("address"),
                rs.getString("contact_no"),
                rs.getString("status")
            );
        }
        return null;
    }

    @Override
    public ArrayList<BranchEntity> getAll() throws Exception {
        ResultSet rs = CrudUtil.executeQuery("SELECT * FROM Branch ORDER BY branch_id ASC");
        ArrayList<BranchEntity> list = new ArrayList<>();
        while (rs.next()) {
            list.add(new BranchEntity(
                rs.getString("branch_id"),
                rs.getString("branch_name"),
                rs.getString("address"),
                rs.getString("contact_no"),
                rs.getString("status")
            ));
        }
        return list;
    }
}
