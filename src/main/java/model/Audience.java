package model;

public class Audience extends User {

  private String foodPreference;
  private String[] preferredCategories;
  private Event[] favoriteEvents;
  private int age;

  public Audience() {
  }

  public Audience(String username, String firstName, String lastName, String password,
                  String email, String phone, int age, City city, String foodPreference,
                  String[] preferredCategories) {
    super(username, firstName, lastName, password, email, phone, city);
    role = "Audience";
    this.foodPreference = foodPreference;
    this.preferredCategories = preferredCategories;
    this.age = age;
  }
}
