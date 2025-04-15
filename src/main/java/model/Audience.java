package model;

public class Audience extends User {

  private String foodPreference;
  private String[] preferredCategories;
  private Event[] favoriteEvents;

  public Audience(String username, String firstName, String lastName, String password,
                  String email, String phone, int age, City city, String foodPreference,
                  String[] preferredCategories) {
    super(username, firstName, lastName, password, email, phone, age, city);
    role = "Audience";
    this.foodPreference = foodPreference;
    this.preferredCategories = preferredCategories;
  }
}
