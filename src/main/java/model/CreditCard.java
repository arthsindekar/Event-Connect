package model;

import java.time.LocalDate;

public class CreditCard {
  private int cardNumber;
  private String cardHolderName;
  private LocalDate expiryMonth;
  private int cvv;

  public CreditCard(int cardNumber, String cardHolderName, LocalDate expiryMonth, int cvv) {
    this.cardNumber = cardNumber;
    this.cardHolderName = cardHolderName;
    this.expiryMonth = expiryMonth;
    this.cvv = cvv;
  }

  public int getCardNumber() {
    return cardNumber;
  }

}
