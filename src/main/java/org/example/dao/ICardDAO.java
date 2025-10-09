package org.example.dao;

import java.util.Date;
import java.util.List;

public interface ICardDAO {

  void createCard(Integer userId, String number, String holder, Date expirationDate);

  CardEntity getCard(Integer cardId);

  List<CardEntity> getCards(List<Integer> cardIds);

  void updateCard(Integer cardId, String number, String holder, Date expirationDate);

  void deleteCard(Integer cardId);


}
