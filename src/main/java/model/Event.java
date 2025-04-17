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

}