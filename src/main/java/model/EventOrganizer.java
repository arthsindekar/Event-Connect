package model;

public class EventOrganizer extends User {
  private String organization;
  private int eventsConducted;

  public EventOrganizer() {
    super();
  }

  public EventOrganizer(String username, String firstName, String lastName,
                        String password, String email, String phone, City city,
                        String organization, int eventsConducted) {
    super(username, firstName, lastName, password, email, phone, city);
    role = "Event Organizer";
    this.organization = organization;
    this.eventsConducted = eventsConducted;
  }

  public String getOrganization() {
    return organization;
  }

  public void setOrganization(String organization) {
    this.organization = organization;
  }



  public int getEventsConducted() {
    return eventsConducted;
  }

  public void setEventsConducted(int eventsConducted) {
    this.eventsConducted = eventsConducted;
  }
}
