/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.ijse.service.custom.impl;

import lk.ijse.dto.CategoryDto;
import lk.ijse.service.custom.CategoryService;
import java.util.ArrayList;
import lk.ijse.dao.DaoFactory;
import lk.ijse.dao.custom.CategoryDao;
import lk.ijse.entity.CategoryEntity;

/**
 *
 * @author Jalina Sandaru
 */
public class CategoryServiceImpl implements CategoryService{

     private CategoryDao categoryDao = (CategoryDao) DaoFactory.getInstance().getDao(DaoFactory.DaoType.CATEGORY);
    
    @Override
    public boolean addCategory(CategoryDto dto) throws Exception {
        CategoryEntity entity = new CategoryEntity(
            dto.getId(),
            dto.getName(),
            dto.getDescription(),
            dto.getBasePriceFactor(),
            dto.getWeekendMultiplier(),
            dto.getLateFeePerDay(),
            dto.getStatus()
        );
        return categoryDao.save(entity);
    }

    @Override
    public String deleteCategory(String id) throws Exception {
                boolean ok = categoryDao.delete(id);
        return ok ? "Deleted" : "Not Deleted";
    }

    @Override
    public String updateCategory(CategoryDto dto) throws Exception {
                CategoryEntity entity = new CategoryEntity(
            dto.getId(),
            dto.getName(),
            dto.getDescription(),
            dto.getBasePriceFactor(),
            dto.getWeekendMultiplier(),
            dto.getLateFeePerDay(),
            dto.getStatus()
        );
        boolean ok = categoryDao.update(entity);
        return ok ? "Updated" : "Not Updated";
    }

    @Override
    public CategoryDto searchCategory(String id) throws Exception {
        CategoryEntity e = categoryDao.search(id);
        if (e == null) return null;
        return new CategoryDto(
            e.getCategoryId(),
            e.getCategoryName(),
            e.getDescription(),
            e.getBasePriceFactor(),
            e.getWeekendMultiplier(),
            e.getLateFeePerDay(),
            e.getStatus()
        );
    }

    @Override
    public ArrayList<CategoryDto> getAllCategories() throws Exception {
        ArrayList<CategoryEntity> entities = categoryDao.getAll();
        ArrayList<CategoryDto> dtos = new ArrayList<>();
        for (CategoryEntity e : entities) {
            dtos.add(new CategoryDto(
                e.getCategoryId(),
                e.getCategoryName(),
                e.getDescription(),
                e.getBasePriceFactor(),
                e.getWeekendMultiplier(),
                e.getLateFeePerDay(),
                e.getStatus()
            ));
        }
        return dtos;
    }
    
}
