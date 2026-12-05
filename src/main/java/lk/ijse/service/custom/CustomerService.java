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
import lk.ijse.dto.CustomerDto;
import lk.ijse.service.SuperService;

public interface CustomerService extends SuperService {
    public boolean addCustomer(CustomerDto dto) throws Exception;
    public String deleteCustomer(String id) throws Exception;
    public String updateCustomer(CustomerDto dto) throws Exception;
    public CustomerDto searchCustomer(String id) throws Exception;
    public ArrayList<CustomerDto> getAllCustomers() throws Exception;
}