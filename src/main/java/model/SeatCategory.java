package model;

public class SeatCategory {
  private String category;

  public SeatCategory() {
  }

  public SeatCategory(String category) {
    this.category = category;
  }
  public String getCategory() {
    return category;
  }
  public void setCategory(String category) {
    this.category = category;
  }
  @Override
  public String toString() {
    return category;
  }

}
