//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package controller;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;


import model.Audience;
import model.City;
import model.CreditCard;
import model.DAO.CreditCardDAO;
import model.DAO.SeatAllocationDAO;
import model.DAO.TicketDAO;
import model.Event;
import model.EventOrganizer;
import model.Review;
import model.SeatAllocation;
import model.SeatCategory;
import model.Ticket;
import model.User;
import model.Vendor;
import model.Venue;
import model.DAO.DatabaseUtil;
import model.DAO.EventDAO;
import model.DAO.IDAO;
import model.DAO.PerformerDAO;
import model.DAO.SeatCategoryDao;
import model.DAO.VendorDAO;
import model.DAO.VenueDAO;
import view.EventConnectView;
import view.EventConnectViewImpl;

public class ControllerImpl implements Features, IController {
  IDAO DAO;
  EventConnectView view = new EventConnectViewImpl();
  List<Event> events = new ArrayList();
  PerformerDAO performerDAO;

  public ControllerImpl() {
  }
  public ControllerImpl(EventConnectView eventConnectView) {
    eventConnectView.addFeatures(this);
  }

  public void addEvent(Event event) {
    this.DAO = new EventDAO();

    try {
      this.DAO.save(event);
    } catch (Exception e) {
      this.view.outputResponse(e.getMessage());
    }

  }

  public void addSeatCategory(String category) {
    this.DAO = new SeatCategoryDao();
    SeatCategory seatCategory = new SeatCategory();
    seatCategory.setCategory(category);
    try {
      this.DAO.save(seatCategory);
    } catch (Exception e) {
      this.view.outputResponse(e.getMessage());
    }

  }

  public void allocateSeat(Event event, String category, int seatCount, int price) throws SQLException {
    this.DAO = new SeatAllocationDAO();

    SeatAllocation seatAllocation = new SeatAllocation(event, seatCount, price, category);

    try {
      this.DAO.save(seatAllocation);
    } catch (Exception e) {
      throw new SQLException(e);
    }

  }

  public void cancelRegistration(int eventID, String performerId) {
    this.performerDAO = new PerformerDAO();

    try {
      this.performerDAO.cancelRegistration(eventID, performerId);
    } catch (Exception e) {
      this.view.outputResponse(e.getMessage());
    }

  }

  public void confirmParticipation(int eventID, String performerId) {
    this.performerDAO = new PerformerDAO();

    try {
      this.performerDAO.confirmParticipation(eventID, performerId);
    } catch (Exception e) {
      this.view.outputResponse(e.getMessage());
    }

  }

  public List<Event> getUpcomingEventsInVendorCity(String vendorUsername) {
    VendorDAO vendorDao = new VendorDAO();
    List<Event> upcomingEvents = new ArrayList();

    try {
      upcomingEvents = vendorDao.getUpcomingEventsInVendorCity(vendorUsername);
    } catch (Exception e) {
      this.view.outputResponse(e.getMessage());
    }

    return upcomingEvents;
  }

  public List<Event> getAllUpcomingEvents() {
    EventDAO eventDAO = new EventDAO();
    List<Event> upcomingEvents = new ArrayList();

    try {
      upcomingEvents = eventDAO.getAllUpcomingEvents();
    } catch (Exception e) {
      this.view.outputResponse(e.getMessage());
    }

    return upcomingEvents;
  }

  public Event getEventDetails(int eventId) {
    return null;
  }

  public List<EventOrganizer> getAllEventOrganisers(String vendorUsername) {
    List<EventOrganizer> eventOrganizerList = new ArrayList();

    try (Connection conn = DatabaseUtil.getConnection()) {
      CallableStatement stmt = conn.prepareCall("{call show_org_for_vendors(?)}");
      stmt.setString(1, vendorUsername);
      ResultSet rs = stmt.executeQuery();

      while(rs.next()) {
        String firstName = rs.getString("firstname");
        String lastName = rs.getString("lastname");
        String mobileNumber = rs.getString("mobile_number");
        String email = rs.getString("emailid");
        EventOrganizer eventOrganizer = new EventOrganizer();
        eventOrganizer.setFirstName(firstName);
        eventOrganizer.setLastName(lastName);
        eventOrganizer.setEmail(email);
        eventOrganizer.setPhone(mobileNumber);
        eventOrganizerList.add(eventOrganizer);
      }
    } catch (SQLException e) {
      this.view.outputResponse(e.getMessage());
    }

    return eventOrganizerList;
  }

  public List<Event> getPerformerRegisteredEvents(String performerUsername) {
    List<Event> performerRegisteredEvents = new ArrayList();
    this.performerDAO = new PerformerDAO();

    try {
      performerRegisteredEvents = this.performerDAO.getAllEventsForPerformers(performerUsername);
    } catch (Exception e) {
      this.view.outputResponse(e.getMessage());
    }

    return performerRegisteredEvents;
  }

  public List<Venue> getVenueList() {
    List<Venue> venueList = new ArrayList();
    VenueDAO venueDAO = new VenueDAO();

    try {
      venueList = venueDAO.getVenue();
    } catch (Exception e) {
      this.view.outputResponse(e.getMessage());
    }

    return venueList;
  }

  public List<Event> getEventListForOrg(String eventOrganizerUsername) {
    List<Event> eventList = new ArrayList<>();
    try(Connection conn = DatabaseUtil.getConnection();) {
      CallableStatement stmt = conn.prepareCall("{call show_events_for_org(?)}");
      stmt.setString(1, eventOrganizerUsername);
      ResultSet rs = stmt.executeQuery();

      while(rs.next()) {
        int eventId = rs.getInt("event_id");
        String eventName = rs.getString("event_name");
        String description = rs.getString("event_description");
        String eventType = rs.getString("event_Type");
        LocalDateTime startDate = rs.getTimestamp("event_start").toLocalDateTime();
        LocalDateTime endDate = rs.getTimestamp("event_end").toLocalDateTime();
        String venueName = rs.getString("venue_name");
        int is_active = rs.getInt("is_active");
        int num_performers = rs.getInt("num_performers");
        int available_tickets = rs.getInt("available_tickets");
        Event event = new Event();
        event.setEventID(eventId);
        event.setEventName(eventName);
        event.setEventDescription(description);
        event.setEventType(eventType);
        event.setEventStart(startDate);
        event.setEventEnd(endDate);
        boolean active = false;
        if (is_active == 1) {
          active = true;
        }
        event.setActive(active);
        event.setTotalTickets(available_tickets);
        event.setNumPerformers(num_performers);
        Venue venue = new Venue();
        venue.setName(venueName);
        event.setVenue(venue);
        eventList.add(event);
      }

    } catch (SQLException e) {
      this.view.outputResponse(e.getMessage());
    }
    return eventList;
  }

  @Override
  public List<SeatCategory> getCategories() {
    List<SeatCategory> seatCategories = new ArrayList();
    try(Connection conn = DatabaseUtil.getConnection();) {
      CallableStatement stmt = conn.prepareCall("{call get_category}");
      ResultSet rs = stmt.executeQuery();

      while(rs.next()) {
        SeatCategory seatCategory = new SeatCategory();
        String seatCategoryName = rs.getString("category");
        seatCategory.setCategory(seatCategoryName);
        seatCategories.add(seatCategory);
      }
    } catch (SQLException e) {
      this.view.outputResponse(e.getMessage());
    }
    return seatCategories;
  }

  @Override
  public void updateEvent(Event event) throws SQLException {
    DAO = new EventDAO();
    try {
      DAO.update(event);
    } catch (Exception e) {
      throw new SQLException(e.getMessage());
    }
  }

  @Override
  public List<Vendor> getAllVendorsForOrganiser(EventOrganizer currentOrganizer) {
    VendorDAO vendorDAO = new VendorDAO();
    List<Vendor> vendorList = new ArrayList();
    try {
      vendorList = vendorDAO.getAllVendorsForOrganiser(currentOrganizer);
    } catch (Exception e) {
      this.view.outputResponse(e.getMessage());
    }
    return vendorList;
  }

  @Override
  public void hireVendorForEvent(Vendor vendor, Event event) {
    try(Connection conn = DatabaseUtil.getConnection();) {
      CallableStatement stmt = conn.prepareCall("{call event_org_hires_vendor(?, ?)}");
      stmt.setInt(1,event.getEventID());
      stmt.setString(2, vendor.getUsername());
      stmt.execute();
    } catch (SQLException e) {
      this.view.outputResponse(e.getMessage());
    }
  }

  @Override
  public List<Review> getReviewsForEvent(Event event) {
    List<Review> reviewList = new ArrayList();
    try(Connection conn = DatabaseUtil.getConnection();) {
      CallableStatement stmt = conn.prepareCall("{call display_reviews_for_event_org(?)}");
      stmt.setInt(1,event.getEventID());
      ResultSet rs = stmt.executeQuery();
      while(rs.next()) {
        Review review = new Review();
        //title,description,rating,username,e.event_name
        String title = rs.getString("title");
        String description = rs.getString("description");
        int rating = rs.getInt("rating");
        String username = rs.getString("username");
        User user = new Audience();
        user.setUsername(username);
        review.setTitle(title);
        review.setUser(user);
        review.setContent(description);
        review.setRating(rating);
        reviewList.add(review);
      }
    } catch (SQLException e) {
      this.view.outputResponse(e.getMessage());
    }
    return reviewList;
  }

  //utkarsh
  @Override
  public List<Event> getRegisteredEvents(User user) {
    EventDAO eventDAO = new EventDAO();
    List<Event> eventList = eventDAO.getAudienceEvents(user);
    return eventList.stream().filter(Event::isActive).collect(Collectors.toList());
  }

  private List<Event> getEvents() {
    List<Event> events = new ArrayList<>();
    City city1 = new City("Boston", "MA");
    Venue venue = new Venue(1, "Cultural Center", 75, "Huntington Street",
            city1, "02155", 100);
    EventOrganizer organizer1 = new EventOrganizer("CulturalCell", null, null, null, null, null,
            city1, "Northeastern cultural cell", 54);
    List<SeatAllocation> seatAllocations = new ArrayList<>();
    int seatCount = 24;
    SeatAllocation seatAllocation1 = new SeatAllocation(seatCount, 15, "Bronze");
    SeatAllocation seatAllocation2 = new SeatAllocation(seatCount, 25, "Silver");
    SeatAllocation seatAllocation3 = new SeatAllocation(seatCount, 30, "Gold");
    List<Ticket> tickets = new ArrayList<>();
    for(int i = 0; i < seatCount / 6; i++) {
      Character c = (char) (i + 65);
      for(int j = 0; j < 6; j++) {
        //Ticket ticket = new Ticket(i+j, c.toString() + (j + 1), null, null);
        //tickets.add(ticket);
      }
    }

    seatAllocation1.setTickets(tickets);
    seatAllocation2.setTickets(tickets);
    seatAllocation3.setTickets(tickets);
    seatAllocations.add(seatAllocation1);
    seatAllocations.add(seatAllocation2);
    seatAllocations.add(seatAllocation3);
    Event event1 = new Event(1, "Diwali Celebration", "Festival of lights",
            "Festival", LocalDateTime.of(2025, 10, 28, 10, 0),
            LocalDateTime.of(2025, 10, 28, 12, 0), true, venue,
            "Offline", organizer1, null, 0, 0, seatAllocations);
    Event event2 = new Event(1, "Career Studio", "Career workshop",
            "Conference", LocalDateTime.of(2025, 5, 10, 11, 0),
            LocalDateTime.of(2025, 5, 11, 11, 30), true, venue,
            "Offline", organizer1, null, 0, 0, seatAllocations);
    events.add(event1);
    events.add(event2);
    events.add(event1);
    events.add(event2);
    events.add(event1);
    events.add(event2);
    events.add(event1);
    events.add(event2);
    return events;
  }

  @Override
  public List<Event> getPersonalizedEvents(User user) {
    EventDAO eventDAO = new EventDAO();
    List<Event> eventList = eventDAO.getPersonalizedEvents(user);
    return eventList.stream().filter(Event::isActive).collect(Collectors.toList());
  }

  @Override
  public List<Event> getAttendedEvents(User user) {
    return getEvents();
  }

  @Override
  public Review getReview(User user, Event event) {
    Review review1 = new Review(1, "Awesome Event !!!", "The event was great, the food " +
            "arrangements and celebration was really good", 3, user);
    event.addReview(review1);
    List<Review> reviewsList = event.getReviews();
    reviewsList =reviewsList.stream().filter(review -> review.getUser().equals(user))
            .collect(Collectors.toList());
    if (reviewsList.isEmpty()) {
      return null;
    }
    return null;//reviewsList.get(0);
  }

  @Override
  public Map<String, Boolean> getSeatList(Event event, String category) {
    Map<String, Boolean> seatList = new TreeMap<>();
    TicketDAO ticketDAO = new TicketDAO();
    List<Ticket> tickets = ticketDAO.getAllSeats(event);
    for (Ticket ticket : tickets) {
      if (ticket.getCategory().equals(category)) {
        if (ticket.getOrderId() != 0 || LocalDateTime.now().isBefore(ticket.getHoldUntil())) {
          seatList.put(ticket.getSeatNumber(), true);
        }
        else {
          seatList.put(ticket.getSeatNumber(), false);
        }
      }
    }
    return seatList;
  }

  @Override
  public void reserveTickets(Event event, Map<String, List<String>> selectedSeats) {
    TicketDAO ticketDAO = new TicketDAO();
    List<Ticket> tickets = ticketDAO.getAllSeats(event);
    List<Integer> ticketIds = new ArrayList<>();
    for (String category : selectedSeats.keySet()) {
      List<String> seats = selectedSeats.get(category);
      for (String seat : seats) {
        for (Ticket ticket : tickets) {
          if (ticket.getSeatNumber().equals(seat)) {
            ticketIds.add(ticket.getId());
            break;
          }
        }
      }
    }
    List<String> ticketIdString = new ArrayList<>();
    ticketIds.forEach(id -> ticketIdString.add(id.toString()));
    String idList = String.join(",", ticketIdString);
    ticketDAO.reserveTickets(idList);
  }

  @Override
  public List<CreditCard> getCreditCards(User user) {
    CreditCardDAO creditCardDAO = new CreditCardDAO();
    return creditCardDAO.getUserCreditCards(user);
  }
}
