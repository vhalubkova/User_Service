package org.example.dao;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.util.Date;
import java.util.Objects;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;


@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "card_info")
@ToString(exclude = "user")

public class CardEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Integer id;

  @ManyToOne
  @JoinColumn(name = "user_id", insertable = false, updatable = false)
  private UserEntity user;

  @Column(name = "user_id")
  private Integer userId;
  private String number;
  private String holder;
  @Column(name = "expiration_date")
  private Date expirationDate;

  public CardEntity(Integer userId, String number, String holder, Date expirationDate) {
    this.userId = userId;
    this.number = number;
    this.holder = holder;
    this.expirationDate = expirationDate;
  }

  @Override
  public boolean equals(Object o) {
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CardEntity that = (CardEntity) o;
    return Objects.equals(id, that.id) && Objects.equals(userId, that.userId)
        && Objects.equals(number, that.number) && Objects.equals(holder,
        that.holder) && Objects.equals(expirationDate, that.expirationDate);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, userId, number, holder, expirationDate);
  }
}
