package controller;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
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
import model.CreditCard;
import model.DAO.CreditCardDAO;
import model.DAO.ReviewDAO;
import model.DAO.SeatAllocationDAO;
import model.DAO.TicketDAO;
import model.DAO.UserDAO;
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
  PerformerDAO performerDAO;

  EventConnectView view;

  public ControllerImpl(EventConnectView eventConnectView) {
    this.view = eventConnectView;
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

  @Override
  public void createUser(String username,String firstName, String lastName, String password,
                         String emailId, String phone, String role, String food, Integer age,
                         String city, String state, String orgName, String perfType,
                         String perfDescription, String vendorType, Integer rate) {
    UserDAO userDAO = new UserDAO();
    try {
      userDAO.userSignup(username, firstName, lastName, password, emailId, phone, role,
              food, age, city, state, orgName, perfType, perfDescription, vendorType, rate);
      view.outputResponse("User created successfully, Please Login");
    } catch (Exception e) {
      view.outputResponse(e.getMessage());
    }
  }

  @Override
  public void downloadTickets(String eventName, LocalDateTime eventStart, LocalDateTime eventEnd,
                              String seatList, int price) throws IOException {
    String fileName = "tickets.txt";
    File file = new File(fileName);
    try (FileWriter fileWriter = new FileWriter(file)) {
      fileWriter.append(eventName).append("\n");
      fileWriter.append(String.valueOf(eventStart)).append(" to ");
      fileWriter.append(String.valueOf(eventEnd)).append("\n");
      fileWriter.append(seatList).append("\n");
      if (price != 0) {
        fileWriter.append("Total: $").append(String.valueOf(price)).append("\n");
      }
    }
    catch (IOException e) {
      throw new IOException(e.getMessage());
    }
  }

  //utkarsh
  @Override
  public List<Event> getRegisteredEvents(User user) {
    List<Event> eventList = new ArrayList<>();
    try {
      EventDAO eventDAO = new EventDAO();
      eventList = eventDAO.getAudienceEvents(user);

    } catch (Exception e) {
      view.outputResponse(e.getMessage());
    }
    return eventList.stream().filter(Event::isActive).collect(Collectors.toList());
  }


  @Override
  public List<Event> getPersonalizedEvents(User user) {
    List<Event> eventList = new ArrayList<>();
    try {
      EventDAO eventDAO = new EventDAO();
      eventList = eventDAO.getPersonalizedEvents(user);

    } catch (Exception e) {
      view.outputResponse(e.getMessage());
    }
    return eventList.stream().filter(Event::isActive).collect(Collectors.toList());
  }

  @Override
  public List<Event> getAttendedEvents(User user) {
    List<Event> eventList = new ArrayList<>();
    try {
      EventDAO eventDAO = new EventDAO();
      eventList = eventDAO.getAudienceEvents(user);

    } catch (Exception e) {
      view.outputResponse(e.getMessage());
    }
    return eventList.stream().filter(event -> !event.isActive()).collect(Collectors.toList());
  }

  @Override
  public Review getReview(User user, Event event) {
    Review review = null;
    try {
      ReviewDAO reviewDAO = new ReviewDAO();
      review = reviewDAO.getReviewForAudience(event, user);
    } catch (Exception e) {
      view.outputResponse(e.getMessage());
    }
    if (review == null) {
      return null;
    }
    return review;
  }

  @Override
  public Map<String, Boolean> getSeatList(Event event, String category) {
    Map<String, Boolean> seatList = new TreeMap<>();
    List<Ticket> tickets = null;
    try {
      TicketDAO ticketDAO = new TicketDAO();
      tickets = ticketDAO.getAllSeats(event);
    } catch (Exception e) {
      view.outputResponse(e.getMessage());
    }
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
    try {
      TicketDAO ticketDAO = new TicketDAO();
      List<Ticket> tickets = ticketDAO.getAllSeats(event);
      String idList = getIdList(selectedSeats, tickets);
      ticketDAO.reserveTickets(idList);
    } catch (Exception e) {
      view.outputResponse(e.getMessage());
    }
  }

  private String getIdList(Map<String, List<String>> selectedSeats, List<Ticket> tickets) {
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
    return idList;
  }

  @Override
  public List<CreditCard> getCreditCards(User user) {
    List<CreditCard> creditCardList = new ArrayList<>();
    try {
      CreditCardDAO creditCardDAO = new CreditCardDAO();
      creditCardList = creditCardDAO.getUserCreditCards(user);

    } catch (Exception e) {
      view.outputResponse(e.getMessage());
    }
    return creditCardList;
  }

  @Override
  public void addCreditCard(CreditCard creditCard, User user) {
    try {
      CreditCardDAO creditCardDAO = new CreditCardDAO();
      creditCardDAO.addCreditCard(creditCard.getCardNumber(), creditCard.getCardHolderName(),
              creditCard.getExpiryMonth(), creditCard.getCvv(), user);
    } catch (Exception e) {
      view.outputResponse(e.getMessage());
    }
  }

  @Override
  public void generateInvoice(Event event, User user, Map<String, List<String>> selectedSeats,
                              CreditCard creditCard) {
    try {
      TicketDAO ticketDAO = new TicketDAO();
      List<Ticket> tickets = ticketDAO.getAllSeats(event);
      String idList = getIdList(selectedSeats, tickets);
      ticketDAO.generateTicketInvoice(idList, user, String.valueOf(creditCard.getCardNumber()));
    } catch (Exception e) {
      view.outputResponse(e.getMessage());
    }
  }

  @Override
  public void audiencePageRefresh(User user, Features features) {
    ((EventConnectViewImpl) view).audiencePageRefresh(features, user);
  }

  @Override
  public void cancelPayment(Event event, Map<String, List<String>> selectedSeats) {
    try {
      TicketDAO ticketDAO = new TicketDAO();
      List<Ticket> tickets = ticketDAO.getAllSeats(event);
      String idList = getIdList(selectedSeats, tickets);
      ticketDAO.cancelPayment(idList);
    } catch (Exception e) {
      view.outputResponse(e.getMessage());
    }
  }

  @Override
  public List<Ticket> getTicketsForEvent(Event event, User user) {
    List<Ticket> tickets = new ArrayList<>();
    try {
      TicketDAO ticketDAO = new TicketDAO();
      tickets = ticketDAO.getTicketForAudienceEvent(event, user);
    } catch (Exception e) {
      view.outputResponse(e.getMessage());
    }
    return tickets;
  }

  @Override
  public void cancelTicket(Integer orderId) {
    try {
      TicketDAO ticketDAO = new TicketDAO();
      ticketDAO.cancelTicket(orderId);
    } catch (Exception e) {
      view.outputResponse(e.getMessage());
    }
  }

  @Override
  public void addReview(Review review) {
    try {
      ReviewDAO reviewDAO = new ReviewDAO();
      reviewDAO.addReview(review);
    } catch (Exception e) {
      view.outputResponse(e.getMessage());
    }
  }

  @Override
  public void deleteReview(Review review) {
    try {
      ReviewDAO reviewDAO = new ReviewDAO();
      reviewDAO.deleteReview(review);
    } catch (Exception e) {
      view.outputResponse(e.getMessage());
    }
  }

  @Override
  public User loginUser(String username, String password, String role) {
    User user = null;
    try {
      UserDAO userDAO = new UserDAO();
      user = userDAO.loginUser(username, password, role);
    } catch (Exception e) {
      view.outputResponse(e.getMessage());
    }
    return user;
  }
}
