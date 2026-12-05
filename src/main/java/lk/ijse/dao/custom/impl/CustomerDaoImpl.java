/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.ijse.dao.custom.impl;

import java.sql.ResultSet;
import java.util.ArrayList;
import lk.ijse.dao.CrudUtil;
import lk.ijse.dao.custom.CustomerDao;
import lk.ijse.entity.CustomerEntity;

/**
 *
 * @author Jalina Sandaru
 */
public class CustomerDaoImpl implements CustomerDao {

    @Override
    public boolean save(CustomerEntity entity) throws Exception {
        return CrudUtil.executeUpdate(
            "INSERT INTO Customer (customer_id, full_name, nic_passport, contact_no, email, address, membership_level_id, status) VALUES (?,?,?,?,?,?,?,?)", 
            entity.getCustomerId(),
            entity.getName(),
            entity.getNicPassport(),
            entity.getContactNo(),
            entity.getEmail(),
            entity.getAddress(),
            entity.getMembershipLevelId(),
            entity.getStatus()
        );
    }

    @Override
    public boolean update(CustomerEntity entity) throws Exception {
        return CrudUtil.executeUpdate(
            "UPDATE Customer SET full_name=?, nic_passport=?, contact_no=?, email=?, address=? , membership_level_id=?, status=? WHERE customer_id=?",
            entity.getName(),
            entity.getNicPassport(),
            entity.getContactNo(),
            entity.getEmail(),
            entity.getAddress(),
            entity.getMembershipLevelId(),
            entity.getStatus(),
            entity.getCustomerId()
        );
    }

    @Override
    public boolean delete(String id) throws Exception {
        return CrudUtil.executeUpdate("UPDATE Customer SET status='Inactive' WHERE customer_id=?", id);
    }

    @Override
    public CustomerEntity search(String id) throws Exception {
        ResultSet rs = CrudUtil.executeQuery("SELECT * FROM Customer WHERE customer_id=?", id);
        if(rs.next()){
            return new CustomerEntity(
                rs.getString("customer_id"),
                rs.getString("full_name"),
                rs.getString("nic_passport"),
                rs.getString("contact_no"),
                rs.getString("email"),
                rs.getString("address"),
                rs.getString("membership_level_id"),
                rs.getString("status")
            );
        }
        return null;
    }

    @Override
    public ArrayList<CustomerEntity> getAll() throws Exception {
        ResultSet rs = CrudUtil.executeQuery("SELECT * FROM Customer ORDER BY customer_id ASC");
        ArrayList<CustomerEntity> list = new ArrayList<>();
        while(rs.next()){
            list.add(new CustomerEntity(
                rs.getString("customer_id"),
                rs.getString("full_name"),
                rs.getString("nic_passport"),
                rs.getString("contact_no"),
                rs.getString("email"),
                rs.getString("address"),
                rs.getString("membership_level_id"),
                rs.getString("status")
            ));
        }
        return list;
    }
    
}
