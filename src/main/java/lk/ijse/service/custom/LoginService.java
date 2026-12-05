/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package lk.ijse.service.custom;

/**
 *
 * @author Jalina Sandaru
 */
import lk.ijse.entity.UserEntity;
import lk.ijse.service.SuperService;

public interface LoginService extends SuperService {
    public boolean authenticate(String username, String password);
    public void setCurrentUser(UserEntity user);
    public UserEntity getCurrentUser();
    public boolean isLoggedIn();
    public boolean hasRole(String role);
    public boolean isAdmin();
    public boolean isBranchManager();
    public boolean isStaff();
    public void logout();
}
