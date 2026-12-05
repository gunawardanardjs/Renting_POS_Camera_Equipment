package lk.ijse.dao.custom.impl;

import lk.ijse.dao.custom.ReservationDao;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import lk.ijse.dao.CrudUtil;
import lk.ijse.entity.ReservationEntity;
import java.sql.Date;

public class ReservationDaoImpl implements ReservationDao {

    @Override
    public boolean save(ReservationEntity entity) throws Exception {
        return CrudUtil.executeUpdate(
                "INSERT INTO reservations (reservation_id, equipment_id, customer_id, branch_id, " +
                        "start_date, end_date, status, created_by) VALUES (?,?,?,?,?,?,?,?)",
                entity.getReservationId(),
                entity.getEquipmentId(),
                entity.getCustomerId(),
                entity.getBranchId(),
                entity.getStartDate(),
                entity.getEndDate(),
                entity.getStatus(),
                entity.getCreatedBy()
        );
    }

    @Override
    public boolean update(ReservationEntity entity) throws Exception {
        return CrudUtil.executeUpdate(
                "UPDATE reservations SET status=? WHERE reservation_id=?",
                entity.getStatus(),
                entity.getReservationId()
        );
    }

    @Override
    public boolean delete(String id) throws Exception {
        return CrudUtil.executeUpdate(
                "UPDATE reservations SET status='Cancelled' WHERE reservation_id=?", id
        );
    }

    @Override
    public ReservationEntity search(String id) throws Exception {
        ResultSet rs = CrudUtil.executeQuery(
                "SELECT * FROM reservations WHERE reservation_id=?", id
        );
        if (rs.next()) {
            return extractReservationFromResultSet(rs);
        }
        return null;
    }

    @Override
    public ArrayList<ReservationEntity> getAll() throws Exception {
        ResultSet rs = CrudUtil.executeQuery(
                "SELECT * FROM reservations ORDER BY reservation_id ASC"
        );
        ArrayList<ReservationEntity> list = new ArrayList<>();
        while (rs.next()) {
            list.add(extractReservationFromResultSet(rs));
        }
        return list;
    }

    @Override
    public ArrayList<ReservationEntity> getActiveReservations() throws Exception {
        ResultSet rs = CrudUtil.executeQuery(
                "SELECT * FROM reservations WHERE status='Active' ORDER BY start_date"
        );
        ArrayList<ReservationEntity> list = new ArrayList<>();
        while (rs.next()) {
            list.add(extractReservationFromResultSet(rs));
        }
        return list;
    }

    @Override
    public boolean updateStatus(String id, String status) throws Exception {
        return CrudUtil.executeUpdate(
                "UPDATE reservations SET status=? WHERE reservation_id=?", status, id
        );
    }

    private ReservationEntity extractReservationFromResultSet(ResultSet rs) throws SQLException {
        return new ReservationEntity(
                rs.getString("reservation_id"),
                rs.getString("equipment_id"),
                rs.getString("customer_id"),
                rs.getString("branch_id"),
                processSqlDate(rs.getDate("start_date")),
                processSqlDate(rs.getDate("end_date")),
                rs.getString("status"),
                rs.getString("created_by")
        );
    }

    private LocalDate processSqlDate(Date date){
        return date != null ? date.toLocalDate() : null;
    }
}
