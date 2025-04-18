package model;

public class Review {
  private Integer id;
  private String title;
  private String content;
  private int rating;
  private User user;
  private Event event;

  public Review() {
  }

  public Review(Integer id, String title, String content, int rating, User user, Event event) {
    this.id = id;
    this.title = title;
    this.content = content;
    this.rating = rating;
    this.user = user;
    this.event = event;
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

  public void setId(int id) {
    this.id = id;
  }

  public void setTitle(String title) {
    this.title = title;
  }

  public void setContent(String content) {
    this.content = content;
  }

  public void setRating(int rating) {
    this.rating = rating;
  }

  public void setUser(User user) {
    this.user = user;
  }

  public void setEvent(Event event) {
    this.event = event;
  }

  public Event getEvent() {
    return event;
  }

  public Integer getId() {
    return id;
  }
}
