package model;

import java.time.LocalDateTime;

public class Ticket {
  private int id;
  private String seatNumber;
  private String category;
  private Event event;
  private Integer orderId;
  private LocalDateTime holdUntil;

  public Ticket(int id, String seatNumber, String category, Event event, Integer orderId,
                LocalDateTime holdUntil) {
    this.id = id;
    this.seatNumber = seatNumber;
    this.category = category;
    this.event = event;
    this.orderId = orderId;
    this.holdUntil = holdUntil;
  }

  public String getSeatNumber() {
    return seatNumber;
  }

  public String getCategory() {
    return category;
  }

  public Integer getOrderId() {
    return orderId;
  }

  public LocalDateTime getHoldUntil() {
    return holdUntil;
  }

  public int getId() {
    return id;
  }
}
