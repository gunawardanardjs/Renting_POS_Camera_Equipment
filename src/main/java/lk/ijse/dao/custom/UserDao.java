/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package lk.ijse.dao.custom;

/**
 *
 * @author Jalina Sandaru
 */

import lk.ijse.dao.CrudDao;
import lk.ijse.entity.UserEntity;

public interface UserDao extends CrudDao<UserEntity, String> {
	public UserEntity authenticate(String username, String password) throws Exception;

}
