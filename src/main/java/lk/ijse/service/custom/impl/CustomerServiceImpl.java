/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.ijse.service.custom.impl;

import lk.ijse.dto.CustomerDto;
import lk.ijse.service.custom.CustomerService;
import java.util.ArrayList;
import lk.ijse.dao.DaoFactory;
import lk.ijse.dao.custom.CustomerDao;
import lk.ijse.entity.CustomerEntity;

/**
 *
 * @author Jalina Sandaru
 */
public class CustomerServiceImpl implements CustomerService {

    private CustomerDao customerDao = (CustomerDao) DaoFactory.getInstance().getDao(DaoFactory.DaoType.CUSTOMER);

    @Override
    public boolean addCustomer(CustomerDto dto) throws Exception {
        CustomerEntity entity = new CustomerEntity(
                dto.getId(),
                dto.getName(),
                dto.getNic() != null ? dto.getNic() : "",
                dto.getPhone(),
                dto.getEmail(),
                dto.getAddress(),
                dto.getMembershipLevel(),
                dto.getStatus());
        return customerDao.save(entity);
    }

    @Override
    public String deleteCustomer(String id) throws Exception {
        boolean ok = customerDao.delete(id);
        return ok ? "Deleted" : "Not Deleted";
    }

    @Override
    public String updateCustomer(CustomerDto dto) throws Exception {
        CustomerEntity entity = new CustomerEntity(
                dto.getId(),
                dto.getName(),
                dto.getNic() != null ? dto.getNic() : "",
                dto.getPhone(),
                dto.getEmail(),
                dto.getAddress(),
                dto.getMembershipLevel(),
                dto.getStatus());
        boolean ok = customerDao.update(entity);
        return ok ? "Updated" : "Not Updated";
    }

    @Override
    public CustomerDto searchCustomer(String id) throws Exception {
        CustomerEntity e = customerDao.search(id);
        if (e == null)
            return null;
        return new CustomerDto(
                e.getCustomerId(),
                e.getName(),
                e.getNicPassport(),
                e.getContactNo(),
                e.getEmail(),
                e.getAddress(),
                e.getMembershipLevelId(),
                e.getStatus());
    }

    @Override
    public ArrayList<CustomerDto> getAllCustomers() throws Exception {
        ArrayList<CustomerEntity> entities = customerDao.getAll();
        ArrayList<CustomerDto> dtos = new ArrayList<>();
        for (CustomerEntity e : entities) {
            dtos.add(new CustomerDto(
                    e.getCustomerId(),
                    e.getName(),
                    e.getNicPassport(),
                    e.getContactNo(),
                    e.getEmail(),
                    e.getAddress(),
                    e.getMembershipLevelId(),
                    e.getStatus()
                ));
        }
        return dtos;
    }

}
