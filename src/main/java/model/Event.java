package model;

import java.time.LocalDateTime;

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
  private SeatAllocation[] seatAllocation;

  public Event(int eventID, String eventName, String eventDescription, String eventType,
               LocalDateTime eventStart, LocalDateTime eventEnd, boolean isActive, Venue venue,
               String mode, EventOrganizer eventOrganizer, String[] celebrityList,
               int totalTickets, int numPerformers, SeatAllocation[] seatAllocation) {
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
  }

}