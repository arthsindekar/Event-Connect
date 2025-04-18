package model;

import java.time.LocalDate;

public class CreditCard {
  private long cardNumber;
  private String cardHolderName;
  private LocalDate expiryMonth;
  private int cvv;

  public CreditCard(long cardNumber, String cardHolderName, LocalDate expiryMonth, int cvv) {
    this.cardNumber = cardNumber;
    this.cardHolderName = cardHolderName;
    this.expiryMonth = expiryMonth;
    this.cvv = cvv;
  }

  public long getCardNumber() {
    return cardNumber;
  }

  public String getCardHolderName() {
    return cardHolderName;
  }

  public LocalDate getExpiryMonth() {
    return expiryMonth;
  }

  public int getCvv() {
    return cvv;
  }

}
