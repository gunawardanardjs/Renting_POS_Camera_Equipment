/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.ijse.service.custom.impl;


import lk.ijse.dao.DaoFactory;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import lk.ijse.dao.custom.EquipmentDao;
import lk.ijse.dao.custom.ReservationDao;
import lk.ijse.db.DBConnection;
import lk.ijse.dto.ReservationDto;
import lk.ijse.entity.EquipmentEntity;
import lk.ijse.entity.ReservationEntity;
import lk.ijse.service.custom.ReservationService;
/**
 *
 * @author Jalina Sandaru
 */
public class ReservationServiceImpl implements ReservationService{
    
    private ReservationDao reservationDao = (ReservationDao) DaoFactory.getInstance().getDao(DaoFactory.DaoType.RESERVATION);
    private EquipmentDao equipmentDao = (EquipmentDao) DaoFactory.getInstance().getDao(DaoFactory.DaoType.EQUIPMENT);
    
    @Override
    public boolean createReservation(ReservationDto reservationDto) throws Exception {
        Connection connection = DBConnection.getInstance().getConnection();
        try {
            connection.setAutoCommit(false); // Start transaction

            // 1. Check if equipment is available
            EquipmentEntity equipment = equipmentDao.search(reservationDto.getEquipmentId());
            if (equipment == null) {
                throw new Exception("Equipment not found!");
            }
            if (!"Available".equals(equipment.getStatus())) {
                throw new Exception("Equipment is not available for reservation!");
            }

            // 2. Create Reservation record
            ReservationEntity reservationEntity = new ReservationEntity(
                reservationDto.getReservationId(),
                reservationDto.getEquipmentId(),
                reservationDto.getCustomerId(),
                reservationDto.getBranchId(),
                reservationDto.getStartDate(),
                reservationDto.getEndDate(),
                "Active",
                reservationDto.getCreatedBy()
            );

            // Save reservation using direct PreparedStatement for transaction
            String reservationSql = "INSERT INTO Reservation (reservation_id, equipment_id, customer_id, branch_id, " +
                "start_date, end_date, status, created_by) VALUES (?,?,?,?,?,?,?,?)";
            PreparedStatement reservationStmt = connection.prepareStatement(reservationSql);
            reservationStmt.setString(1, reservationEntity.getReservationId());
            reservationStmt.setString(2, reservationEntity.getEquipmentId());
            reservationStmt.setString(3, reservationEntity.getCustomerId());
            reservationStmt.setString(4, reservationEntity.getBranchId());
            reservationStmt.setDate(5, Date.valueOf(reservationEntity.getStartDate()));
            reservationStmt.setDate(6, Date.valueOf(reservationEntity.getEndDate()));
            reservationStmt.setString(7, reservationEntity.getStatus());
            reservationStmt.setString(8, reservationEntity.getCreatedBy());
            reservationStmt.executeUpdate();

            // 3. Update Equipment status to "Reserved"
            String equipmentSql = "UPDATE Equipment SET status='Reserved' WHERE equipment_id=?";
            PreparedStatement equipmentStmt = connection.prepareStatement(equipmentSql);
            equipmentStmt.setString(1, reservationDto.getEquipmentId());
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
    public boolean cancelReservation(String reservationId) throws Exception {
        Connection connection = DBConnection.getInstance().getConnection();
        try {
            connection.setAutoCommit(false);

            // 1. Get reservation details
            ReservationEntity reservation = reservationDao.search(reservationId);
            if (reservation == null) {
                throw new Exception("Reservation not found!");
            }

            // 2. Update Reservation status to Cancelled
            String reservationSql = "UPDATE Reservation SET status='Cancelled' WHERE reservation_id=?";
            PreparedStatement reservationStmt = connection.prepareStatement(reservationSql);
            reservationStmt.setString(1, reservationId);
            reservationStmt.executeUpdate();

            // 3. Update Equipment status back to Available
            String equipmentSql = "UPDATE Equipment SET status='Available' WHERE equipment_id=?";
            PreparedStatement equipmentStmt = connection.prepareStatement(equipmentSql);
            equipmentStmt.setString(1, reservation.getEquipmentId());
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
    public boolean convertReservationToRental(String reservationId, String rentalId) throws Exception {
        ReservationEntity reservation = reservationDao.search(reservationId);
        if (reservation == null) {
            throw new Exception("Reservation not found!");
        }
        
        reservation.setStatus("Converted");
        return reservationDao.update(reservation);
    }

    @Override
    public ReservationDto searchReservation(String id) throws Exception {
        ReservationEntity entity = reservationDao.search(id);
        if (entity == null) return null;
        
        return new ReservationDto(
            entity.getReservationId(),
            entity.getEquipmentId(),
            entity.getCustomerId(),
            entity.getBranchId(),
            entity.getStartDate(),
            entity.getEndDate(),
            entity.getStatus(),
            entity.getCreatedBy(),
            "",
            ""
        );
    }

    @Override
    public ArrayList<ReservationDto> getAllReservations() throws Exception {
        ArrayList<ReservationEntity> entities = reservationDao.getAll();
        ArrayList<ReservationDto> dtos = new ArrayList<>();
        for (ReservationEntity entity : entities) {
            dtos.add(new ReservationDto(
                entity.getReservationId(),
                entity.getEquipmentId(),
                entity.getCustomerId(),
                entity.getBranchId(),
                entity.getStartDate(),
                entity.getEndDate(),
                entity.getStatus(),
                entity.getCreatedBy(),
                "",
                ""
            ));
        }
        return dtos;
    }

    @Override
    public ArrayList<ReservationDto> getActiveReservations() throws Exception {
        ArrayList<ReservationEntity> entities = reservationDao.getActiveReservations();
        ArrayList<ReservationDto> dtos = new ArrayList<>();
        for (ReservationEntity entity : entities) {
            dtos.add(new ReservationDto(
                entity.getReservationId(),
                entity.getEquipmentId(),
                entity.getCustomerId(),
                entity.getBranchId(),
                entity.getStartDate(),
                entity.getEndDate(),
                entity.getStatus(),
                entity.getCreatedBy(),
                "",
                ""
            ));
        }
        return dtos;
    }
    
}
