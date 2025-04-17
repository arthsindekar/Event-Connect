package model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Event {

  private int eventID;
  private String eventName;
  private String eventDescription;
  private String eventType;
  private LocalDateTime eventStart;
  private LocalDateTime eventEnd;
  private boolean isActive;
  private Venue venue;
  private String mode;
  private EventOrganizer eventOrganizer;
  private int totalTickets;
  private int numPerformers;
  private String[] celebrityList;
  private List<SeatAllocation> seatAllocation;
  private List<Review> reviews;

  public Event() {
  }

  public Event(int eventID, String eventName, String eventDescription, String eventType,
               LocalDateTime eventStart, LocalDateTime eventEnd, boolean isActive, Venue venue,
               String mode, EventOrganizer eventOrganizer,
               int totalTickets, int numPerformers) {
    this.eventID = eventID;
    this.eventName = eventName;
    this.eventDescription = eventDescription;
    this.eventType = eventType;
    this.eventStart = eventStart;
    this.eventEnd = eventEnd;
    this.isActive = isActive;
    this.venue = venue;
    this.mode = mode;
    this.eventOrganizer = eventOrganizer;
    this.celebrityList = celebrityList;
    this.totalTickets = totalTickets;
    this.numPerformers = numPerformers;
  }
  public Event(int eventID, String eventName, String eventDescription, String eventType,
            LocalDateTime eventStart, LocalDateTime eventEnd, boolean isActive, Venue venue,
            String mode, EventOrganizer eventOrganizer, String[] celebrityList,
    int totalTickets, int numPerformers, List<SeatAllocation> seatAllocation) {
      this.eventID = eventID;
      this.eventName = eventName;
      this.eventDescription = eventDescription;
      this.eventType = eventType;
      this.eventStart = eventStart;
      this.eventEnd = eventEnd;
      this.isActive = isActive;
      this.venue = venue;
      this.mode = mode;
      this.eventOrganizer = eventOrganizer;
      this.celebrityList = celebrityList;
      this.totalTickets = totalTickets;
      this.numPerformers = numPerformers;
      this.seatAllocation = seatAllocation;
      reviews = new ArrayList<>();
    }





  public int getTotalTickets() {
    return totalTickets;
  }

  public int getNumPerformers() {
    return numPerformers;
  }



  public void setEventID(int eventID) {
    this.eventID = eventID;
  }

  public void setEventName(String eventName) {
    this.eventName = eventName;
  }

  public void setEventDescription(String eventDescription) {
    this.eventDescription = eventDescription;
  }

  public void setEventType(String eventType) {
    this.eventType = eventType;
  }

  public void setEventStart(LocalDateTime eventStart) {
    this.eventStart = eventStart;
  }

  public void setEventEnd(LocalDateTime eventEnd) {
    this.eventEnd = eventEnd;
  }

  public void setActive(boolean active) {
    isActive = active;
  }

  public void setVenue(Venue venue) {
    this.venue = venue;
  }

  public void setMode(String mode) {
    this.mode = mode;
  }

  public void setEventOrganizer(EventOrganizer eventOrganizer) {
    this.eventOrganizer = eventOrganizer;
  }

  public void setTotalTickets(int totalTickets) {
    this.totalTickets = totalTickets;
  }

  public void setNumPerformers(int numPerformers) {
    this.numPerformers = numPerformers;
  }

  public void setCelebrityList(String[] celebrityList) {
    this.celebrityList = celebrityList;
  }



  public int getEventID() {
    return eventID;
  }

  public String getEventName() {
    return eventName;
  }

  public String getEventDescription() {
    return eventDescription;
  }

  public LocalDateTime getEventStart() {
    return eventStart;
  }

  public LocalDateTime getEventEnd() {
    return eventEnd;
  }

  public Venue getVenue() {
    return venue;
  }

  public String getMode() {
    return mode;
  }

  public EventOrganizer getEventOrganizer() {
    return eventOrganizer;
  }

  public String getEventType() {
    return eventType;
  }

  public String[] getCelebrityList() {
    return celebrityList;
  }

  public void addReview(Review review) {
    reviews.add(review);
  }

  public List<Review> getReviews() {
    return reviews;
  }

  public List<SeatAllocation> getSeatAllocation() {
    return seatAllocation;
  }

  public void setSeatAllocation(List<SeatAllocation> seatAllocation) {
    this.seatAllocation = seatAllocation;
  }

  public boolean isActive() {
    return isActive;
  }

  @Override
  public String toString() {
    return getEventName();
  }
}