package model;

public abstract class User {
  private String username;
  private String firstName;
  private String lastName;
  private String password;
  private String email;
  private String phone;
  private int age;
  private City city;
  String role;

  public User(String username, String firstName, String lastName, String password,
              String email, String phone, int age, City city) {
    this.username = username;
    this.firstName = firstName;
    this.lastName = lastName;
    this.password = password;
    this.email = email;
    this.phone = phone;
    this.age = age;
    this.city = city;
    this.role = "";
  }

}
