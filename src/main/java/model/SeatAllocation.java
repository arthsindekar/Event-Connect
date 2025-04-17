package model;

import java.util.List;

public class SeatAllocation {
  private int seatCount;
  private int price;
  private String category;
  private List<Ticket> tickets;

  public SeatAllocation(int seatCount, int price, String category) {
    this.seatCount = seatCount;
    this.price = price;
    this.category = category;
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
