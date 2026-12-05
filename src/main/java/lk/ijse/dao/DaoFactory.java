/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.ijse.dao;

/**
 *
 * @author Jalina Sandaru
 */
import lk.ijse.dao.custom.impl.BranchDaoImpl;
import lk.ijse.dao.custom.impl.*;

public class DaoFactory {
    private static DaoFactory daoFactory;

    private DaoFactory() {}

    public static DaoFactory getInstance() {
        if (daoFactory == null) {
            daoFactory = new DaoFactory();
        }
        return daoFactory;
    }

    public SuperDao getDao(DaoType daoType) {
        switch (daoType) {
            case USER:
                return new UserDaoImpl();
            case EQUIPMENT:
                return new EquipmentDaoImpl();
            case BRANCH:
                return new BranchDaoImpl();
            case CATEGORY:
                return new CategoryDaoImpl();
            case CUSTOMER:
                return new CustomerDaoImpl();
            case RENTAL:
                return new RentalDaoImpl();
            case RESERVATION:
                return new ReservationDaoImpl();
            default:
                return null;
        }
    }

    public enum DaoType {
        USER, EQUIPMENT, BRANCH, CATEGORY, CUSTOMER, RENTAL, RESERVATION
    }
}