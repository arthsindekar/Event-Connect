package model;

public class EventOrganizer extends User {
  private String organization;
  private int eventsConducted;

  public EventOrganizer(String username, String firstName, String lastName,
                        String password, String email, String phone, int age, City city) {
    super(username, firstName, lastName, password, email, phone, age, city);
    role = "Event Organizer";
  }
}
