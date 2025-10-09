package org.example.dao;

import java.util.Date;
import java.util.List;

public interface IUserDAO {

  void createUser(String name, String surname, Date birthDate, String email);

  UserEntity getUser(Integer userId);

  List<UserEntity> getUsers(List<Integer> userIds);

  UserEntity getUserByEmail(String email);

  void updateUser(Integer userId, String name, String surname, Date birthDate, String email);

  void deleteUser(Integer userId);


}
