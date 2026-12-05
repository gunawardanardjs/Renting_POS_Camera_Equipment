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
import lk.ijse.entity.RentalEntity;
import java.util.ArrayList;

public interface RentalDao extends CrudDao<RentalEntity, String> {
    ArrayList<RentalEntity> getOverdueRentals() throws Exception;
    ArrayList<RentalEntity> getActiveRentals() throws Exception;
    boolean updateOverdueStatus() throws Exception;
}