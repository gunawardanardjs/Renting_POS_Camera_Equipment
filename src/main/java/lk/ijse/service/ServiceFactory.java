/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.ijse.service;

/**
 *
 * @author Jalina Sandaru
 */
import lk.ijse.service.custom.impl.*;

public class ServiceFactory {
    private static ServiceFactory serviceFactory;

    private ServiceFactory() {}

    public static ServiceFactory getInstance() {
        if (serviceFactory == null) {
            serviceFactory = new ServiceFactory();
        }
        return serviceFactory;
    }

    public enum ServiceType {
        USER, EQUIPMENT, BRANCH, CATEGORY, CUSTOMER, RENTAL, RESERVATION
    }

    public SuperService getService(ServiceType serviceType) {
        switch (serviceType) {
            case USER:
                return LoginServiceImpl.getInstance();
            case EQUIPMENT:
                return new EquipmentServiceImpl();
            case BRANCH:
                return new BranchServiceImpl();
            case CATEGORY:
                return new CategoryServiceImpl();
            case CUSTOMER:
                return new CustomerServiceImpl();
            case RENTAL:
                return new RentalServiceImpl();
            case RESERVATION:
                return new ReservationServiceImpl();
            default:
                return null;
        }
    }
}