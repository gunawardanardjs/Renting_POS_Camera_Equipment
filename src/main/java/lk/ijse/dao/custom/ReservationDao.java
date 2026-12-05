/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package lk.ijse.dao.custom;

/**
 *
 * @author Jalina Sandaru
 */
import lk.ijse.dao.CrudDao;
import lk.ijse.entity.ReservationEntity;
import java.util.ArrayList;

public interface ReservationDao extends CrudDao<ReservationEntity, String> {
    ArrayList<ReservationEntity> getActiveReservations() throws Exception;
    boolean updateStatus(String id, String status) throws Exception;
}