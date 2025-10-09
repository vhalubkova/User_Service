package org.example.dao;

import java.util.Date;
import java.util.List;
import lombok.AllArgsConstructor;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

@AllArgsConstructor
public class CardDAO implements ICardDAO {

  private final SessionCreator sessionCreator;

  @Override
  public void createCard(Integer userId, String number, String holder, Date expirationDate) {
    Session session = sessionCreator.getSession();
    Transaction transaction = session.beginTransaction();
    try (session) {
      session.persist(new CardEntity(userId, number, holder, expirationDate));
      transaction.commit();
    } catch (Exception e) {
      transaction.rollback();
      throw new RuntimeException();
    }
  }

  @Override
  public CardEntity getCard(Integer cardId) {
    Session session = sessionCreator.getSession();
    Transaction transaction = session.beginTransaction();
    try (session) {
      CardEntity card = session.get(CardEntity.class, cardId);
      transaction.commit();
      return card;
    } catch (Exception e) {
      transaction.rollback();
      throw new RuntimeException();
    }
  }

  @Override
  public List<CardEntity> getCards(List<Integer> cardIds) {
    Session session = sessionCreator.getSession();
    Transaction transaction = session.beginTransaction();
    try (session) {
      Query<CardEntity> cards = session.createQuery(
          "SELECT c FROM CardEntity c WHERE c.id in :cardIds", CardEntity.class);
      cards.setParameter("cardIds", cardIds);
      List<CardEntity> listOfCards = cards.list();
      transaction.commit();
      return listOfCards;
    } catch (Exception e) {
      transaction.rollback();
      throw new RuntimeException();
    }
  }

  @Override
  public void updateCard(Integer cardId, String number, String holder, Date expirationDate) {
    Session session = sessionCreator.getSession();
    Transaction transaction = session.beginTransaction();
    try (session) {
      CardEntity card = session.get(CardEntity.class, cardId);
      card.setNumber(number);
      card.setHolder(holder);
      card.setExpirationDate(expirationDate);
      session.merge(card);
      transaction.commit();
    } catch (Exception e) {
      transaction.rollback();
      throw new RuntimeException();
    }
  }

  @Override
  public void deleteCard(Integer cardId) {
    Session session = sessionCreator.getSession();
    Transaction transaction = session.beginTransaction();
    try (session) {
      session.createNativeQuery("DELETE FROM card_info WHERE card_info.id =:cardId",
              CardEntity.class)
          .setParameter("cardId", cardId)
          .executeUpdate();
      transaction.commit();

    } catch (Exception e) {
      transaction.rollback();
      throw new RuntimeException();
    }
  }

}
