/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.ijse.service.custom.impl;

import lk.ijse.dao.DaoFactory;
import lk.ijse.dao.custom.UserDao;
import lk.ijse.entity.UserEntity;
import lk.ijse.service.custom.LoginService;

/**
 *
 * @author Jalina Sandaru
 */
public class LoginServiceImpl implements LoginService{

    private static LoginServiceImpl loginService;
    private UserEntity currentUser;

    private UserDao userDao = (UserDao) DaoFactory.getInstance().getDao(DaoFactory.DaoType.USER);

    public LoginServiceImpl() {
    }

    public static LoginServiceImpl getInstance() {
        if (loginService == null) {
            loginService = new LoginServiceImpl();
        }
        return loginService;
    }

    public void setCurrentUser(UserEntity user) {
        this.currentUser = user;
    }

    public UserEntity getCurrentUser() {
        return currentUser;
    }
    
    public boolean isLoggedIn() {
        return currentUser != null;
    }
    
    public boolean hasRole(String role) {
        return currentUser != null && currentUser.getRole().equals(role);
    }
    
    public boolean isAdmin() {
        return hasRole("Admin");
    }
    
    public boolean isBranchManager() {
        return hasRole("Branch Manager");
    }
    
    public boolean isStaff() {
        return hasRole("Staff");
    }
    
    @Override
    public boolean authenticate(String username, String password) {
        try {
            UserEntity user = userDao.authenticate(username, password);
            if (user != null) {
                setCurrentUser(user);
                return true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public void logout() {
                currentUser = null;
    }
    
}
