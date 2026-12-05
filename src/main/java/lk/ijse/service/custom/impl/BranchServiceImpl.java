/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.ijse.service.custom.impl;

import lk.ijse.dto.BranchDto;
import lk.ijse.service.custom.BranchService;
import java.util.ArrayList;
import lk.ijse.dao.DaoFactory;
import lk.ijse.dao.custom.BranchDao;
import lk.ijse.entity.BranchEntity;
/**
 *
 * @author Jalina Sandaru
 */
public class BranchServiceImpl implements BranchService{

    private BranchDao branchDao = (BranchDao) DaoFactory.getInstance().getDao(DaoFactory.DaoType.BRANCH);

    
    @Override
    public boolean addBranch(BranchDto branch) throws Exception {
         BranchEntity entity = new BranchEntity(branch.getId(), branch.getName(), branch.getAddress(), branch.getContact(), branch.getStatus());
        return branchDao.save(entity);

    }

    @Override
    public String deleteBranch(String id) throws Exception {
        java.sql.ResultSet rs = lk.ijse.dao.CrudUtil.executeQuery(
            "SELECT COUNT(*) as count FROM Equipment WHERE branch_id=?", id);
        if (rs.next() && rs.getInt("count") > 0) {
            throw new Exception("Cannot delete branch: Equipment records exist for this branch!");
        }
        
        rs = lk.ijse.dao.CrudUtil.executeQuery(
            "SELECT COUNT(*) as count FROM Rental WHERE branch_id=?", id);
        if (rs.next() && rs.getInt("count") > 0) {
            throw new Exception("Cannot delete branch: Rental records exist for this branch!");
        }
        
        rs = lk.ijse.dao.CrudUtil.executeQuery(
            "SELECT COUNT(*) as count FROM Reservation WHERE branch_id=?", id);
        if (rs.next() && rs.getInt("count") > 0) {
            throw new Exception("Cannot delete branch: Reservation records exist for this branch!");
        }
        
        boolean ok = branchDao.delete(id);
        return ok ? "Deleted" : "Not Deleted";
    }

    @Override
    public String updateBranch(BranchDto branch) throws Exception {
        BranchEntity entity = new BranchEntity(branch.getId(), branch.getName(), branch.getAddress(), branch.getContact(), branch.getStatus());
        boolean ok = branchDao.update(entity);
        return ok ? "Updated" : "Not Updated";
    }

    @Override
    public BranchDto searchBranch(String id) throws Exception {
                BranchEntity e = branchDao.search(id);
        if (e == null) return null;
        return new BranchDto(e.getId(), e.getName(), e.getAddress(), e.getContact(), e.getStatus());
    }

    @Override
    public ArrayList<BranchDto> getAllBranches() throws Exception {
        ArrayList<BranchEntity> all = branchDao.getAll();
        ArrayList<BranchDto> dtos = new ArrayList<>();
        for (BranchEntity e : all) {
            dtos.add(new BranchDto(e.getId(), e.getName(), e.getAddress(), e.getContact(), e.getStatus()));
        }
        return dtos;
    }
    
}
