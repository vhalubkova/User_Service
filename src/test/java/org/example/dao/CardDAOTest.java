package org.example.dao;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.sql.Timestamp;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CardDAOTest {

  private SessionCreator sessionCreator;
  private CardDAO cardDao;
  private UserDAO userDao;

  @BeforeEach
  void setUp() {
    sessionCreator = new SessionCreator();
    cardDao = new CardDAO(sessionCreator);
    userDao = new UserDAO(sessionCreator);
  }

  @Test
  void createCard() {
    cardDao.createCard(1,"1111111111111111", "AAA", new Timestamp(2030 - 1900, 6, 1, 0, 0, 0, 0));
    CardEntity cardEntity = cardDao.getCard(1);
    assertEquals("1111111111111111", cardEntity.getNumber());
  }


  @Test
  void getCard() {
    userDao.createUser("AAA", "BBB", new Timestamp(2001 - 1900, 5, 25, 0, 0, 0, 0),"aaabbb@mail");
    cardDao.createCard(1,"1111111111111111", "AAA", new Timestamp(2030 - 1900, 6, 1, 0, 0, 0, 0));
    CardEntity cardEntity = cardDao.getCard(1);
    assertEquals("1111111111111111",cardEntity.getNumber());
    assertEquals("AAA",cardEntity.getHolder());
  }

  @Test
  void getCards() {

  }

  @Test
  void updateCard() {
  }

  @Test
  void deleteCard() {
  }

  @AfterEach
  void tearDown() throws Exception {
    sessionCreator.close();
  }
}