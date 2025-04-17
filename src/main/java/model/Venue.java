package model;

public class Venue {
  private int id;
  private String name;
  private int streetNumber;
  private String streetName;
  private City city;
  private String zip;
  private int capacity;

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

}
