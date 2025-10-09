package org.example.dao;

import java.util.Date;
import java.util.List;
import lombok.AllArgsConstructor;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

@AllArgsConstructor

public class UserDAO implements IUserDAO {

  private final SessionCreator sessionCreator;

  @Override
  public void createUser(String name, String surname, Date birthDate, String email) {
    Session session = sessionCreator.getSession();
    Transaction transaction = session.beginTransaction();
    try (session) {
      session.persist(new UserEntity(name, surname, birthDate, email));
      transaction.commit();
    } catch (Exception e) {
      transaction.rollback();
      throw new RuntimeException();
    }
  }

  @Override
  public UserEntity getUser(Integer userId) {
    Session session = sessionCreator.getSession();
    Transaction transaction = session.beginTransaction();
    try (session) {
      UserEntity user = session.get(UserEntity.class, userId);
      transaction.commit();
      return user;
    } catch (Exception e) {
      transaction.rollback();
      throw new RuntimeException();
    }
  }

  @Override
  public List<UserEntity> getUsers(List<Integer> userIds) {
    Session session = sessionCreator.getSession();
    Transaction transaction = session.beginTransaction();
    try (session) {
      Query<UserEntity> users = session.createQuery(
          "SELECT u FROM UserEntity u WHERE u.id in :userIds", UserEntity.class);
      users.setParameter("userIds", userIds);

      List<UserEntity> listOfUsers = users.list();
      transaction.commit();
      return listOfUsers;
    } catch (Exception e) {
      transaction.rollback();
      throw new RuntimeException();
    }

  }

  @Override
  public UserEntity getUserByEmail(String email) {
    Session session = sessionCreator.getSession();
    Transaction transaction = session.beginTransaction();
    try (session) {
      Query<UserEntity> user = session.createNamedQuery(UserEntity.GET_USER_BY_EMAIL,
          UserEntity.class);
      user.setParameter("email", email);
      UserEntity userEntity = user.uniqueResult();
      transaction.commit();
      return userEntity;
    } catch (Exception e) {
      transaction.rollback();
      throw new RuntimeException();
    }
  }

  @Override
  public void updateUser(Integer userId, String name, String surname, Date birthDate,
      String email) {
    Session session = sessionCreator.getSession();
    Transaction transaction = session.beginTransaction();
    try (session) {
      UserEntity user = session.get(UserEntity.class, userId);
      user.setName(name);
      user.setSurname(surname);
      user.setBirthDate(birthDate);
      user.setEmail(email);
      session.merge(user);
      transaction.commit();
    } catch (Exception e) {
      transaction.rollback();
      throw new RuntimeException();
    }
  }

  @Override
  public void deleteUser(Integer userId) {
    Session session = sessionCreator.getSession();
    Transaction transaction = session.beginTransaction();
    try (session) {
      UserEntity user = session.get(UserEntity.class, userId);
      user.getCards();
      session.remove(user);
//      session.createNativeQuery("DELETE FROM users WHERE users.id =:userId",UserEntity.class)
//          .setParameter("userId",userId)
//          .executeUpdate();
      transaction.commit();

    } catch (Exception e) {
      transaction.rollback();
      throw new RuntimeException();
    }
  }
}
