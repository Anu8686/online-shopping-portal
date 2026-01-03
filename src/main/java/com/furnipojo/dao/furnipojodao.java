package com.furnipojo.dao;

import java.util.List;
import com.furni.pojo.userinfo;

public interface furnipojodao {
    boolean addUser(userinfo user);
    boolean updateUser(userinfo user);
    boolean deleteUser(int userId);
    userinfo getUserByLoginCredential(String credential, String password);
    List<userinfo> getAllUsers();
    boolean isUsernameExists(String username);
    boolean isEmailExists(String email);
}
