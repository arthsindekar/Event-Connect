package model;

import java.util.List;

public class SeatAllocation {
  private int seatCount;
  private int price;
  private String category;
  private Event event;
  private List<Ticket> tickets;

  public SeatAllocation(Event event,int seatCount, int price, String category) {
    this.event = event;
    this.seatCount = seatCount;
    this.price = price;
    this.category = category;
  }

  public SeatAllocation(int seatCount, int price, String category) {
    this.seatCount = seatCount;
    this.price = price;
    this.category = category;
  }



  public void setSeatCount(int seatCount) {
    this.seatCount = seatCount;
  }



  public void setPrice(int price) {
    this.price = price;
  }



  public void setCategory(String category) {
    this.category = category;
  }

  public Event getEvent() {
    return event;
  }

  public void setEvent(Event event) {
    this.event = event;
  }

  public int getSeatCount() {
    return seatCount;
  }

  public int getPrice() {
    return price;
  }

  public String getCategory() {
    return category;
  }

  public List<Ticket> getTickets() {
    return tickets;
  }

  public void setTickets(List<Ticket> tickets) {
    this.tickets = tickets;
  }
}
