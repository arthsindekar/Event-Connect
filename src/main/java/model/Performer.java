package model;

public class Performer extends User {
  String performerType;
  String description;

  public Performer() {
  }

  public Performer(String username, String firstName, String lastName,
                   String password, String email, String phone, City city) {
    super(username, firstName, lastName, password, email, phone, city);
  }
}
