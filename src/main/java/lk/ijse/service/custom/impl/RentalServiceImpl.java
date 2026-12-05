/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.ijse.service.custom.impl;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import lk.ijse.dao.DaoFactory;
import lk.ijse.dao.custom.EquipmentDao;
import lk.ijse.dao.custom.RentalDao;
import lk.ijse.db.DBConnection;
import lk.ijse.dto.RentalDto;
import lk.ijse.entity.EquipmentEntity;
import lk.ijse.entity.RentalEntity;
import lk.ijse.service.custom.RentalService;

public class RentalServiceImpl implements RentalService {
    private RentalDao rentalDao = (RentalDao) DaoFactory.getInstance().getDao(DaoFactory.DaoType.RENTAL);
    private EquipmentDao equipmentDao = (EquipmentDao) DaoFactory.getInstance().getDao(DaoFactory.DaoType.EQUIPMENT);

    @Override
    public boolean createRental(RentalDto rentalDto) throws Exception {
        Connection connection = DBConnection.getInstance().getConnection();
        try {
            connection.setAutoCommit(false); // Start transaction

            // 1. Check if equipment is available
            EquipmentEntity equipment = equipmentDao.search(rentalDto.getEquipmentId());
            if (equipment == null) {
                throw new Exception("Equipment not found!");
            }
            if (!"Available".equals(equipment.getStatus())) {
                throw new Exception("Equipment is not available for rental!");
            }

            // 2. Create Rental record
            RentalEntity rentalEntity = new RentalEntity(
                rentalDto.getRentalId(),
                rentalDto.getEquipmentId(),
                rentalDto.getCustomerId(),
                rentalDto.getBranchId(),
                null, // reservationId
                rentalDto.getStartDate(),
                rentalDto.getEndDate(),
                null, // actualReturnDate
                rentalDto.getRentalAmount(),
                0.0, // securityDeposit (can be calculated)
                0.0, // membershipDiscount
                0.0, // longRentalDiscount
                rentalDto.getFinalAmount(),
                rentalDto.getPaymentStatus(),
                "Active", // rentalStatus
                0.0, // lateFee
                0.0, // damageCharge
                null, // damageDescription
                0.0, // totalCharges
                0.0, // refundAmount
                0.0, // additionalPayment
                null, // createdBy (can be set from session)
                null  // returnedBy
            );

            // Save rental using direct PreparedStatement for transaction
            String rentalSql = "INSERT INTO Rental (rental_id, equipment_id, customer_id, branch_id, reservation_id, " +
                "start_date, end_date, rental_amount, security_deposit, membership_discount, " +
                "long_rental_discount, final_amount, payment_status, rental_status, created_by) " +
                "VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            PreparedStatement rentalStmt = connection.prepareStatement(rentalSql);
            rentalStmt.setString(1, rentalEntity.getRentalId());
            rentalStmt.setString(2, rentalEntity.getEquipmentId());
            rentalStmt.setString(3, rentalEntity.getCustomerId());
            rentalStmt.setString(4, rentalEntity.getBranchId());
            rentalStmt.setString(5, rentalEntity.getReservationId());
            rentalStmt.setDate(6, Date.valueOf(rentalEntity.getStartDate()));
            rentalStmt.setDate(7, Date.valueOf(rentalEntity.getEndDate()));
            rentalStmt.setDouble(8, rentalEntity.getRentalAmount());
            rentalStmt.setDouble(9, rentalEntity.getSecurityDeposit());
            rentalStmt.setDouble(10, rentalEntity.getMembershipDiscount());
            rentalStmt.setDouble(11, rentalEntity.getLongRentalDiscount());
            rentalStmt.setDouble(12, rentalEntity.getFinalAmount());
            rentalStmt.setString(13, rentalEntity.getPaymentStatus());
            rentalStmt.setString(14, rentalEntity.getRentalStatus());
            rentalStmt.setString(15, rentalEntity.getCreatedBy());
            rentalStmt.executeUpdate();

            // 3. Update Equipment status to "Rented"
            String equipmentSql = "UPDATE Equipment SET status='Rented' WHERE equipment_id=?";
            PreparedStatement equipmentStmt = connection.prepareStatement(equipmentSql);
            equipmentStmt.setString(1, rentalDto.getEquipmentId());
            equipmentStmt.executeUpdate();

            connection.commit(); // Commit transaction
            return true;
        } catch (Exception e) {
            connection.rollback(); // Rollback on error
            throw e;
        } finally {
            connection.setAutoCommit(true); // Reset auto-commit
        }
    }

    @Override
    public boolean returnRental(String rentalId, Date returnDate, double lateFee, 
                               double damageCharge, String damageDescription, String returnedBy) throws Exception {
        Connection connection = DBConnection.getInstance().getConnection();
        try {
            connection.setAutoCommit(false);

            // 1. Get rental details
            RentalEntity rental = rentalDao.search(rentalId);
            if (rental == null) {
                throw new Exception("Rental not found!");
            }

            // 2. Calculate charges
            double totalCharges = rental.getFinalAmount() + lateFee + damageCharge;
            double refundAmount = rental.getSecurityDeposit() - (totalCharges - rental.getFinalAmount());
            double additionalPayment = 0.0;
            if (refundAmount < 0) {
                additionalPayment = Math.abs(refundAmount);
                refundAmount = 0.0;
            }

            String rentalStatus = "Returned";
            if (lateFee > 0 || damageCharge > 0) {
                rentalStatus = "Returned with Charges";
            }

            // 3. Update Rental
            String rentalSql = "UPDATE Rental SET actual_return_date=?, rental_status=?, late_fee=?, " +
                "damage_charge=?, damage_description=?, total_charges=?, refund_amount=?, " +
                "additional_payment=?, returned_by=? WHERE rental_id=?";
            PreparedStatement rentalStmt = connection.prepareStatement(rentalSql);
            rentalStmt.setDate(1, returnDate);
            rentalStmt.setString(2, rentalStatus);
            rentalStmt.setDouble(3, lateFee);
            rentalStmt.setDouble(4, damageCharge);
            rentalStmt.setString(5, damageDescription);
            rentalStmt.setDouble(6, totalCharges);
            rentalStmt.setDouble(7, refundAmount);
            rentalStmt.setDouble(8, additionalPayment);
            rentalStmt.setString(9, returnedBy);
            rentalStmt.setString(10, rentalId);
            rentalStmt.executeUpdate();

            // 4. Update Equipment status to "Available"
            String equipmentSql = "UPDATE Equipment SET status='Available' WHERE equipment_id=?";
            PreparedStatement equipmentStmt = connection.prepareStatement(equipmentSql);
            equipmentStmt.setString(1, rental.getEquipmentId());
            equipmentStmt.executeUpdate();

            connection.commit();
            return true;
        } catch (Exception e) {
            connection.rollback();
            throw e;
        } finally {
            connection.setAutoCommit(true);
        }
    }

    @Override
    public RentalDto searchRental(String id) throws Exception {
        RentalEntity entity = rentalDao.search(id);
        if (entity == null) return null;
        
        return convertToDto(entity);
    }

    @Override
    public ArrayList<RentalDto> getAllRentals() throws Exception {
        ArrayList<RentalEntity> entities = rentalDao.getAll();
        ArrayList<RentalDto> dtos = new ArrayList<>();
        for (RentalEntity entity : entities) {
            dtos.add(convertToDto(entity));
        }
        return dtos;
    }

    @Override
    public ArrayList<RentalDto> getOverdueRentals() throws Exception {
        ArrayList<RentalEntity> entities = rentalDao.getOverdueRentals();
        ArrayList<RentalDto> dtos = new ArrayList<>();
        for (RentalEntity entity : entities) {
            dtos.add(convertToDto(entity));
        }
        return dtos;
    }

    @Override
    public ArrayList<RentalDto> getActiveRentals() throws Exception {
        ArrayList<RentalEntity> entities = rentalDao.getActiveRentals();
        ArrayList<RentalDto> dtos = new ArrayList<>();
        for (RentalEntity entity : entities) {
            dtos.add(convertToDto(entity));
        }
        return dtos;
    }

    @Override
    public boolean updateOverdueStatus() throws Exception {
        return rentalDao.updateOverdueStatus();
    }

    private RentalDto convertToDto(RentalEntity entity) throws Exception {
        RentalDto dto = new RentalDto(
            entity.getRentalId(),
            entity.getEquipmentId(),
            entity.getCustomerId(),
            entity.getBranchId(),
            entity.getStartDate(),
            entity.getEndDate(),
            entity.getRentalAmount(),
            entity.getFinalAmount(),
            entity.getRentalStatus(),
            entity.getPaymentStatus(),
            "",
            "",
            ""
        );

        // Load equipment code
        EquipmentEntity equipment = equipmentDao.search(entity.getEquipmentId());
        if (equipment != null) {
            dto.setEquipmentCode(equipment.getCode());
        }

        // Load customer name
        ResultSet rs = lk.ijse.dao.CrudUtil.executeQuery("SELECT full_name FROM Customer WHERE customer_id=?", entity.getCustomerId());
        if (rs.next()) {
            dto.setCustomerName(rs.getString("full_name"));
        }

        // Load branch name
        rs = lk.ijse.dao.CrudUtil.executeQuery("SELECT branch_name FROM Branch WHERE branch_id=?", entity.getBranchId());
        if (rs.next()) {
            dto.setBranchName(rs.getString("branch_name"));
        }

        return dto;
    }
}