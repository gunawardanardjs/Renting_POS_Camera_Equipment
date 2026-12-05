/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.ijse.service.custom.impl;

import java.util.ArrayList;

import lk.ijse.dao.DaoFactory;
import lk.ijse.dao.custom.EquipmentDao;
import lk.ijse.dto.EquipmentDto;
import lk.ijse.entity.EquipmentEntity;
import lk.ijse.service.custom.EquipmentService;

public class EquipmentServiceImpl implements EquipmentService {
    private EquipmentDao equipmentDao = (EquipmentDao) DaoFactory.getInstance().getDao(DaoFactory.DaoType.EQUIPMENT);

    @Override
    public boolean addEquipment(EquipmentDto equipmentDto) throws Exception {
        EquipmentEntity equipmentEntity = new EquipmentEntity(
                equipmentDto.getId(),
                equipmentDto.getCode(),
                equipmentDto.getCategory(),
                equipmentDto.getBranch(),
                equipmentDto.getBrand(),
                equipmentDto.getModel(),
                equipmentDto.getYear(),
                equipmentDto.getDailyPrice(),
                equipmentDto.getDeposit(),
                equipmentDto.getStatus()
            );
        return equipmentDao.save(equipmentEntity);
    }

    @Override
    public String deleteEquipment(String id) throws Exception {
        // Check for foreign key dependencies
        java.sql.ResultSet rs = lk.ijse.dao.CrudUtil.executeQuery(
            "SELECT COUNT(*) as count FROM Rental WHERE equipment_id=?", id);
        if (rs.next() && rs.getInt("count") > 0) {
            throw new Exception("Cannot delete equipment: Rental records exist for this equipment!");
        }
        
        rs = lk.ijse.dao.CrudUtil.executeQuery(
            "SELECT COUNT(*) as count FROM Reservation WHERE equipment_id=?", id);
        if (rs.next() && rs.getInt("count") > 0) {
            throw new Exception("Cannot delete equipment: Reservation records exist for this equipment!");
        }
        
        boolean ok = equipmentDao.delete(id);
        return ok ? "Deleted" : "Not Deleted";
    }

    @Override
    public String updateEquipment(EquipmentDto equipmentDto) throws Exception {
        EquipmentEntity entity = new EquipmentEntity(
                equipmentDto.getId(),
                equipmentDto.getCode(),
                equipmentDto.getCategory(),
                equipmentDto.getBranch(),
                equipmentDto.getBrand(),
                equipmentDto.getModel(),
                equipmentDto.getYear(),
                equipmentDto.getDailyPrice(),
                equipmentDto.getDeposit(),
                equipmentDto.getStatus());
        boolean ok = equipmentDao.update(entity);
        return ok ? "Updated" : "Not Updated";
    }

    @Override
    public EquipmentDto searchEquipment(String id) throws Exception {
        EquipmentEntity e = equipmentDao.search(id);
        if (e == null) return null;
        return new EquipmentDto(
                e.getId(),
                e.getCode(),
                e.getBrand(),
                e.getModel(),
                e.getYear(),
                e.getStatus(),
                e.getDailyPrice(),
                e.getDeposit(),
                e.getCategory(),
                e.getBranch()
         );
    }

    @Override
    public ArrayList<EquipmentDto> getAllEquipment() throws Exception {
        ArrayList<EquipmentEntity> allEntities = equipmentDao.getAll();
        ArrayList<EquipmentDto> allDtos = new ArrayList<>();
        for (EquipmentEntity entity : allEntities) {
            EquipmentDto dto = new EquipmentDto(
                    entity.getId(),
                    entity.getCode(),
                    entity.getBrand(),
                    entity.getModel(),
                    entity.getYear(),
                    entity.getStatus(),
                    entity.getDailyPrice(),
                    entity.getDeposit(),
                    entity.getCategory(),
                    entity.getBranch()
                    );
            allDtos.add(dto);
        }
        return allDtos;
    }
    
}