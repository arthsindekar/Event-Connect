package model;

public class Vendor extends User {
  private String vendorType;
  private int serviceFee;
  private String vendor_type;
  public Vendor() {
  }

  public Vendor(String username, String firstName, String lastName, String password, String email,
                String phone, City city) {
    super(username, firstName, lastName, password, email, phone, city);
  }
  public String getVendorType() {
    return vendorType;
  }
  public void setVendorType(String vendorType) {
    this.vendorType = vendorType;
  }

  public void setServiceFee(int serviceFee) {
    this.serviceFee = serviceFee;
  }
  public int getServiceFee() {
    return serviceFee;
  }
}
