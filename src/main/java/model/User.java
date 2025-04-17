package model;

public abstract class User {
  private String username;
  private String firstName;
  private String lastName;
  private String password;
  private String email;
  private String phone;
  private City city;
  String role;

  public User() {
  }

  public User(String username, String firstName, String lastName, String password,
              String email, String phone, City city) {
    this.username = username;
    this.firstName = firstName;
    this.lastName = lastName;
    this.password = password;
    this.email = email;
    this.phone = phone;
    this.city = city;
    this.role = "";
  }

  public String getUsername() {
    return username;
  }

  public String getFirstName() {
    return firstName;
  }

  public String getLastName() {
    return lastName;
  }

  public City getCity() {
    return city;
  }



  public String getPassword() {
    return password;
  }

  public String getEmail() {
    return email;
  }

  public String getPhone() {
    return phone;
  }




  public String getRole() {
    return role;
  }

  public void setUsername(String username) {
    this.username = username;
  }

  public void setFirstName(String firstName) {
    this.firstName = firstName;
  }

  public void setLastName(String lastName) {
    this.lastName = lastName;
  }

  public void setPassword(String password) {
    this.password = password;
  }

  public void setEmail(String email) {
    this.email = email;
  }

  public void setPhone(String phone) {
    this.phone = phone;
  }

  public void setCity(City city) {
    this.city = city;
  }

  public void setRole(String role) {
    this.role = role;
  }
}
