/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package lk.ijse.service.custom;

/**
 *
 * @author Jalina Sandaru
 */
import java.util.ArrayList;

import lk.ijse.dto.EquipmentDto;
import lk.ijse.service.SuperService;

public interface EquipmentService extends SuperService {
    public boolean addEquipment(EquipmentDto equipmentDto) throws Exception;
    public String deleteEquipment(String id) throws Exception;
    public String updateEquipment(EquipmentDto equipmentDto) throws Exception;
    public EquipmentDto searchEquipment(String id) throws Exception;
    public ArrayList<EquipmentDto> getAllEquipment() throws Exception;
}
