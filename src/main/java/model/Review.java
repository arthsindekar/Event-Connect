package model;

public class Review {
  private int id;
  private String title;
  private String content;
  private int rating;
  private User user;
  private Event event;

  public Review(int id, String title, String content, int rating, User user) {
    this.id = id;
    this.title = title;
    this.content = content;
    this.rating = rating;
    this.user = user;
  }

  public User getUser() {
    return user;
  }

  public String getTitle() {
    return title;
  }

  public String getContent() {
    return content;
  }

  public int getRating() {
    return rating;
  }
}
