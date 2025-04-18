package controller;

import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;

import model.Event;
import model.EventOrganizer;
import model.Performer;
import model.Ticket;
import model.SeatCategory;
import model.Vendor;
import model.Venue;

import java.util.List;
import java.util.Map;

import model.CreditCard;
import model.Event;
import model.Review;
import model.User;

public interface Features {
  List<Event> getRegisteredEvents(User user);

  List<Event> getPersonalizedEvents(User user);

  List<Event> getAttendedEvents(User user);

  Review getReview(User user, Event event);

  Map<String, Boolean> getSeatList(Event event, String category);

  void reserveTickets(Event event, Map<String, List<String>> selectedSeats);

  List<CreditCard> getCreditCards(User user);

  void addCreditCard(CreditCard creditCard, User user);

  void generateInvoice(Event event, User user, Map<String, List<String>> selectedSeats,
                       CreditCard creditCard);

  void audiencePageRefresh(User user, Features features);

  void addEvent(Event event) throws SQLException;

  void addSeatCategory(String category);

  void allocateSeat(Event event, String category, int seatCount, int price) throws SQLException;

  void cancelRegistration(int eventID, String performerId);

  void confirmParticipation(int eventID, String performerId);

  List<Event> getUpcomingEventsInVendorCity(String vendorUsername);

  List<Event> getAllUpcomingEvents();

  Event getEventDetails(int eventId);

  List<EventOrganizer> getAllEventOrganisers(String vendorUsername);

  List<Event> getPerformerRegisteredEvents(String performerUsername);

  List<Venue> getVenueList();

  List<Event> getEventListForOrg(String eventOrganizerUsername);

  void cancelPayment(Event event, Map<String, List<String>> selectedSeats);

  List<Ticket> getTicketsForEvent(Event event, User user);

  void cancelTicket(Integer orderId);

  void addReview(Review review);

  void deleteReview(Review review);

  User loginUser(String username, String password, String role);

  List<SeatCategory> getCategories();

  void updateEvent(Event event) throws SQLException;

  List<Vendor> getAllVendorsForOrganiser(EventOrganizer currentOrganizer);

  void hireVendorForEvent(Vendor vendor, Event event);

  List<Review> getReviewsForEvent(Event event);

  void createUser(String username,String firstName, String lastName, String password,
                  String emailId, String phone, String role, String food, Integer age,
                  String city, String state, String orgName, String perfType,
                  String perfDescription, String vendorType, Integer rate);

  void downloadTickets(String eventName, LocalDateTime eventStart, LocalDateTime eventEnd,
                       String seatList, int price) throws IOException;
}
