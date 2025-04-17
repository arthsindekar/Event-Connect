package model;

public class Venue {
  private int id;
  private String name;
  private int streetNumber;
  private String streetName;
  private City city;
  private String zip;
  private int capacity;

  public Venue() {
  }

  public Venue(int id, String name, int streetNumber, String streetName, City city,
               String zip, int capacity) {
    this.id = id;
    this.name = name;
    this.streetNumber = streetNumber;
    this.streetName = streetName;
    this.city = city;
    this.zip = zip;
    this.capacity = capacity;
  }

  public String getName() {
    return name;
  }


  public int getId() {
    return id;
  }


  public int getStreetNumber() {
    return streetNumber;
  }

  public String getStreetName() {
    return streetName;
  }

  public City getCity() {
    return city;
  }

  public String getZip() {
    return zip;
  }

  public int getCapacity() {
    return capacity;
  }

  public void setName(String name) {
    this.name = name;
  }

  public void setId(int id) {
    this.id = id;
  }

  public void setStreetName(String streetName){
    this.streetName = name;
  }
  public void setStreetNumber(int streetNumber) {
    this.streetNumber = streetNumber;
  }

  public void setCity(City city) {
    this.city = city;
  }

  public void setZip(String zip) {
    this.zip = zip;
  }

  public void setCapacity(int capacity) {
    this.capacity = capacity;
  }

  @Override
  public String toString() {
    return name;
  }
}
