package org.example.dao;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class UserDAOTest {

  private SessionCreator sessionCreator;
  private UserDAO userDao;
  private CardDAO cardDao;

  @BeforeEach
  void setUp() {
    sessionCreator = new SessionCreator();
    userDao = new UserDAO(sessionCreator);
    cardDao = new CardDAO(sessionCreator);
  }

  @Test
  void createUser() {
    userDao.createUser("AAA", "BBB", new Timestamp(2001 - 1900, 5, 25, 0, 0, 0, 0),"aaabbb@mail");
    UserEntity userEntity = userDao.getUserByEmail("aaabbb@mail");
    assertEquals("aaabbb@mail", userEntity.getEmail());
  }

  @Test
  void getUser() {
    UserEntity user = new UserEntity("A", "A", new Timestamp(2001 - 1900, 0, 10, 0, 0, 0, 0),
        "aaa@gmail.com");
    userDao.createUser(user.getName(), user.getSurname(), user.getBirthDate(), user.getEmail());
    cardDao.createCard(5,"1111222211112222", "AAA", new Timestamp(2030 - 1900, 6, 1, 0, 0, 0, 0));
    UserEntity userEntity = userDao.getUser(5);
    assertEquals(user.getEmail(),userEntity.getEmail());
  }
  @Test
  void getCards() {
    UserEntity user = userDao.getUser(1);
    Collection<CardEntity> cardEntities = user.getCards();
    System.out.println(cardEntities);
    assertEquals(1, cardEntities.size());
  }

  @Test
  void getUsers() {
    List<Integer> args = new ArrayList<>();
    args.add(1);
    args.add(2);
    List<UserEntity> users = userDao.getUsers(args);
    users.forEach(System.out::println);
    List<UserEntity> usersForDif = new ArrayList<>();
    usersForDif.add(
        new UserEntity(1, "Bob", "Rob", new Timestamp(2001 - 1900, 0, 10, 0, 0, 0, 0),
            "jfhbsh@gmail.com"));
    usersForDif.add(
        new UserEntity(2, "Tob", "Lob", new Timestamp(2001 - 1900, 0, 10, 0, 0, 0, 0),
            "tttt@gmail.com"));

    assertEquals(usersForDif.get(0), users.get(0));
    assertEquals(usersForDif.get(1), users.get(1));
  }

  @Test
  void getUserByEmail() {
    UserEntity userEntity = userDao.getUserByEmail("jfhbsh@gmail.com");
    UserEntity user = new UserEntity(1, "Bob", "Rob", new Timestamp(2001 - 1900, 0, 10, 0, 0, 0, 0),
        "jfhbsh@gmail.com");
    assertEquals(user,userEntity);
  }

  @Test
  void updateUser() {
    userDao.createUser("AAA", "BBB", new Timestamp(2001 - 1900, 5, 25, 0, 0, 0, 0),"aaabbb@mail");
    UserEntity user = new UserEntity(1, "Alice", "Rob", new Timestamp(2001 - 1900, 0, 10, 0, 0, 0, 0),
        "alicerob@gmail.com");
    userDao.updateUser(user.getId(),  user.getName(), user.getSurname(), user.getBirthDate(), user.getEmail());
    UserEntity userEntity = userDao.getUser(user.getId());
    assertEquals(user, userEntity);


  }

  @Test
  void deleteUser() {
    userDao.createUser("userForDelete","Del", new Timestamp(2001 - 1900, 5, 25, 0, 0, 0, 0),"userForDelete@mail");
    UserEntity userEntity = userDao.getUserByEmail("userForDelete@mail");
    userDao.deleteUser(userEntity.getId());
    assertEquals(null,userDao.getUserByEmail("userForDelete@mail"));
  }
  @Test
  void deleteUserCASCADE() {
    userDao.deleteUser(1);
    assertEquals(null,cardDao.getCard(1));
  }

  @AfterEach
  void tearDown() throws Exception {
    sessionCreator.close();
  }
}