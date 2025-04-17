package model;

public class Vendor extends User {
  private String vendorType;
  private int serviceFee;
  public Vendor(String username, String firstName, String lastName, String password, String email,
                String phone, City city) {
    super(username, firstName, lastName, password, email, phone, city);
  }
}
